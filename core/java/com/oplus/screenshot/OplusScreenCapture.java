package com.oplus.screenshot;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.SurfaceControl;
import android.window.ScreenCapture;
import android.window.ScreenCaptureInternal;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public class OplusScreenCapture {
    private static final OplusScreenCapture sInstance = new OplusScreenCapture();

    public OplusScreenCapture() {
    }

    public static OplusScreenCapture getInstance() {
        return sInstance;
    }

    public static class CaptureArgs implements Parcelable {
        public static final Creator<CaptureArgs> CREATOR = new Creator<CaptureArgs>() {
            @Override
            public CaptureArgs createFromParcel(Parcel in) {
                return new CaptureArgs();
            }

            @Override
            public CaptureArgs[] newArray(int size) {
                return new CaptureArgs[size];
            }
        };

        int mPixelFormat;
        Rect mSourceCrop;
        float mFrameScaleX = 1.0f;
        float mFrameScaleY = 1.0f;
        boolean mCaptureSecureLayers;
        boolean mAllowProtected;
        boolean mGrayscale;
        boolean mHintForSeamlessTransition;
        long mUid;
        SurfaceControl[] mExcludeLayers;

        public CaptureArgs() {
        }

        CaptureArgs(Builder builder) {
            mPixelFormat = builder.mPixelFormat;
            mSourceCrop = builder.mSourceCrop;
            mFrameScaleX = builder.mFrameScaleX;
            mFrameScaleY = builder.mFrameScaleY;
            mCaptureSecureLayers = builder.mCaptureSecureLayers;
            mAllowProtected = builder.mAllowProtected;
            mGrayscale = builder.mGrayscale;
            mHintForSeamlessTransition = builder.mHintForSeamlessTransition;
            mUid = builder.mUid;
            mExcludeLayers = builder.mExcludeLayers;
        }

        public void release() {
            if (mExcludeLayers != null) {
                for (SurfaceControl layer : mExcludeLayers) {
                    if (layer != null) {
                        layer.release();
                    }
                }
                mExcludeLayers = null;
            }
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
        }

        public static class Builder {
            int mPixelFormat;
            Rect mSourceCrop;
            float mFrameScaleX = 1.0f;
            float mFrameScaleY = 1.0f;
            boolean mCaptureSecureLayers;
            boolean mAllowProtected;
            boolean mGrayscale;
            boolean mHintForSeamlessTransition;
            long mUid;
            SurfaceControl[] mExcludeLayers;

            public Builder() {
            }

            public Builder setPixelFormat(int pixelFormat) {
                mPixelFormat = pixelFormat;
                return this;
            }

            public Builder setSourceCrop(Rect sourceCrop) {
                mSourceCrop = sourceCrop;
                return this;
            }

            public Builder setFrameScale(float frameScale) {
                mFrameScaleX = frameScale;
                mFrameScaleY = frameScale;
                return this;
            }

            public Builder setFrameScale(float frameScaleX, float frameScaleY) {
                mFrameScaleX = frameScaleX;
                mFrameScaleY = frameScaleY;
                return this;
            }

            public Builder setCaptureSecureLayers(boolean captureSecureLayers) {
                mCaptureSecureLayers = captureSecureLayers;
                return this;
            }

            public Builder setAllowProtected(boolean allowProtected) {
                mAllowProtected = allowProtected;
                return this;
            }

            public Builder setGrayscale(boolean grayscale) {
                mGrayscale = grayscale;
                return this;
            }

            public Builder setHintForSeamlessTransition(boolean hint) {
                mHintForSeamlessTransition = hint;
                return this;
            }

            public Builder setUid(long uid) {
                mUid = uid;
                return this;
            }

            public Builder setExcludeLayers(SurfaceControl[] excludeLayers) {
                mExcludeLayers = excludeLayers;
                return this;
            }

            public CaptureArgs build() {
                return new CaptureArgs(this);
            }
        }
    }

    public static class DisplayCaptureArgs extends CaptureArgs {
        public static final Creator<DisplayCaptureArgs> CREATOR =
                new Creator<DisplayCaptureArgs>() {
                    @Override
                    public DisplayCaptureArgs createFromParcel(Parcel in) {
                        return new DisplayCaptureArgs();
                    }

                    @Override
                    public DisplayCaptureArgs[] newArray(int size) {
                        return new DisplayCaptureArgs[size];
                    }
                };

        int mDisplayId;
        int mWidth;
        int mHeight;

        public DisplayCaptureArgs() {
        }

        DisplayCaptureArgs(Builder builder) {
            super(builder);
            mDisplayId = builder.mDisplayId;
            mWidth = builder.mWidth;
            mHeight = builder.mHeight;
        }

        public static class Builder extends CaptureArgs.Builder {
            int mDisplayId;
            int mWidth;
            int mHeight;

            public Builder() {
            }

            public Builder(int displayId) {
                mDisplayId = displayId;
            }

            public Builder setSize(int width, int height) {
                mWidth = width;
                mHeight = height;
                return this;
            }

            @Override
            public DisplayCaptureArgs build() {
                return new DisplayCaptureArgs(this);
            }
        }
    }

    public static class LayerCaptureArgs extends CaptureArgs {
        public static final Creator<LayerCaptureArgs> CREATOR =
                new Creator<LayerCaptureArgs>() {
                    @Override
                    public LayerCaptureArgs createFromParcel(Parcel in) {
                        return new LayerCaptureArgs();
                    }

                    @Override
                    public LayerCaptureArgs[] newArray(int size) {
                        return new LayerCaptureArgs[size];
                    }
                };

        SurfaceControl mLayer;
        boolean mChildrenOnly;

        public LayerCaptureArgs() {
        }

        LayerCaptureArgs(Builder builder) {
            super(builder);
            mLayer = builder.mLayer;
            mChildrenOnly = builder.mChildrenOnly;
        }

        public static class Builder extends CaptureArgs.Builder {
            SurfaceControl mLayer;
            boolean mChildrenOnly;

            public Builder() {
            }

            public Builder(SurfaceControl layer) {
                mLayer = layer;
            }

            public Builder setChildrenOnly(boolean childrenOnly) {
                mChildrenOnly = childrenOnly;
                return this;
            }

            @Override
            public LayerCaptureArgs build() {
                return new LayerCaptureArgs(this);
            }
        }
    }

    public static class ScreenshotHardwareBuffer {
        private final HardwareBuffer mHardwareBuffer;
        private final ColorSpace mColorSpace;
        private final boolean mContainsSecureLayers;
        private final boolean mContainsHdrLayers;
        private final Rect mSourceCrop;
        private final int mWidth;
        private final int mHeight;

        public ScreenshotHardwareBuffer() {
            this(null, null, false, false, null, 0, 0);
        }

        ScreenshotHardwareBuffer(HardwareBuffer hardwareBuffer, ColorSpace colorSpace,
                boolean containsSecureLayers, boolean containsHdrLayers, Rect sourceCrop,
                int width, int height) {
            mHardwareBuffer = hardwareBuffer;
            mColorSpace = colorSpace;
            mContainsSecureLayers = containsSecureLayers;
            mContainsHdrLayers = containsHdrLayers;
            mSourceCrop = sourceCrop;
            mWidth = width;
            mHeight = height;
        }

        public HardwareBuffer getHardwareBuffer() {
            return mHardwareBuffer;
        }

        public ColorSpace getColorSpace() {
            return mColorSpace;
        }

        public boolean containsSecureLayers() {
            return mContainsSecureLayers;
        }

        public boolean containsHdrLayers() {
            return mContainsHdrLayers;
        }

        public Bitmap asBitmap() {
            if (mHardwareBuffer == null) {
                return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            }
            Bitmap bitmap = Bitmap.wrapHardwareBuffer(mHardwareBuffer, mColorSpace);
            if (bitmap == null) {
                return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            }
            bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            if (bitmap == null) {
                return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            }
            if (mSourceCrop != null && !mSourceCrop.isEmpty()
                    && mSourceCrop.left >= 0 && mSourceCrop.top >= 0
                    && mSourceCrop.right <= bitmap.getWidth()
                    && mSourceCrop.bottom <= bitmap.getHeight()) {
                bitmap = Bitmap.createBitmap(bitmap, mSourceCrop.left, mSourceCrop.top,
                        mSourceCrop.width(), mSourceCrop.height());
            }
            if (mWidth > 0 && mHeight > 0
                    && (mWidth != bitmap.getWidth() || mHeight != bitmap.getHeight())) {
                bitmap = Bitmap.createScaledBitmap(bitmap, mWidth, mHeight, true);
            }
            return bitmap;
        }
    }

    public ScreenshotHardwareBuffer captureDisplay(DisplayCaptureArgs args) {
        if (args == null) {
            args = new DisplayCaptureArgs();
        }
        ScreenCapture.ScreenCaptureParams.Builder builder =
                new ScreenCapture.ScreenCaptureParams.Builder(args.mDisplayId);
        if (args.mPixelFormat != 0) {
            builder.setPixelFormat(args.mPixelFormat);
        }
        builder.setSecureContentPolicy(args.mCaptureSecureLayers
                ? ScreenCapture.ScreenCaptureParams.SECURE_CONTENT_POLICY_CAPTURE
                : ScreenCapture.ScreenCaptureParams.SECURE_CONTENT_POLICY_REDACT);
        builder.setProtectedContentPolicy(args.mAllowProtected
                ? ScreenCapture.ScreenCaptureParams.PROTECTED_CONTENT_POLICY_CAPTURE
                : ScreenCapture.ScreenCaptureParams.PROTECTED_CONTENT_POLICY_REDACT);
        AtomicReference<ScreenCapture.ScreenCaptureResult> result = new AtomicReference<>();
        CountDownLatch latch = new CountDownLatch(1);
        ScreenCapture.capture(builder.build(), Runnable::run,
                new android.os.OutcomeReceiver<ScreenCapture.ScreenCaptureResult, Exception>() {
                    @Override
                    public void onResult(ScreenCapture.ScreenCaptureResult captureResult) {
                        result.set(captureResult);
                        latch.countDown();
                    }

                    @Override
                    public void onError(Exception error) {
                        latch.countDown();
                    }
                });
        try {
            latch.await(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        ScreenCapture.ScreenCaptureResult captureResult = result.get();
        if (captureResult == null) {
            return new ScreenshotHardwareBuffer(null, null, false, false, args.mSourceCrop,
                    args.mWidth, args.mHeight);
        }
        return new ScreenshotHardwareBuffer(captureResult.getHardwareBuffer(),
                captureResult.getColorSpace(), false, false, args.mSourceCrop, args.mWidth,
                args.mHeight);
    }

    public ScreenshotHardwareBuffer captureLayers(LayerCaptureArgs args) {
        if (args == null || args.mLayer == null) {
            return new ScreenshotHardwareBuffer();
        }
        ScreenCaptureInternal.LayerCaptureArgs.Builder builder =
                new ScreenCaptureInternal.LayerCaptureArgs.Builder(args.mLayer);
        builder.setSourceCrop(args.mSourceCrop);
        builder.setFrameScale(args.mFrameScaleX, args.mFrameScaleY);
        if (args.mPixelFormat != 0) {
            builder.setPixelFormat(args.mPixelFormat);
        }
        builder.setChildrenOnly(args.mChildrenOnly);
        builder.setExcludeLayers(args.mExcludeLayers);
        builder.setGrayscale(args.mGrayscale);
        builder.setUid(args.mUid);
        ScreenCaptureInternal.ScreenshotHardwareBuffer buffer =
                ScreenCaptureInternal.captureLayers(builder.build());
        if (buffer == null) {
            return new ScreenshotHardwareBuffer();
        }
        return new ScreenshotHardwareBuffer(buffer.getHardwareBuffer(), buffer.getColorSpace(),
                buffer.containsSecureLayers(), buffer.containsHdrLayers(), null, 0, 0);
    }
}
