package android.graphics;

import android.content.res.Resources;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.IAdaptiveIconDrawableExt;
import android.hardware.HardwareBuffer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@android.annotation.Hide
public final class OplusGraphicsExt {
    private static volatile IBitmapStaticExt sBitmapStaticExt;
    private static volatile IBitmapFactoryExt sBitmapFactoryExt;

    private OplusGraphicsExt() {
    }

    public static IBitmapExt bitmapExt() {
        return new BitmapExt();
    }

    public static IBitmapStaticExt bitmapStaticExt() {
        IBitmapStaticExt ext = sBitmapStaticExt;
        if (ext == null) {
            synchronized (OplusGraphicsExt.class) {
                ext = sBitmapStaticExt;
                if (ext == null) {
                    ext = createDonor("android.graphics.BitmapStaticExtImpl",
                            IBitmapStaticExt.class);
                    if (ext == null) {
                        ext = new BitmapStaticExt();
                    }
                    sBitmapStaticExt = ext;
                }
            }
        }
        return ext;
    }

    public static IBitmapFactoryExt bitmapFactoryExt() {
        IBitmapFactoryExt ext = sBitmapFactoryExt;
        if (ext == null) {
            synchronized (OplusGraphicsExt.class) {
                ext = sBitmapFactoryExt;
                if (ext == null) {
                    ext = createDonor("android.graphics.BitmapFactoryExtImpl",
                            IBitmapFactoryExt.class);
                    if (ext == null) {
                        ext = new BitmapFactoryExt();
                    }
                    sBitmapFactoryExt = ext;
                }
            }
        }
        return ext;
    }

    private static <T> T createDonor(String name, Class<T> type) {
        try {
            Object ext = Class.forName(name).getConstructor(Object.class)
                    .newInstance(new Object[] {null});
            return type.cast(ext);
        } catch (Throwable t) {
            return null;
        }
    }

    public static IBaseCanvasExt baseCanvasExt(BaseCanvas canvas) {
        return new BaseCanvasExt(canvas);
    }

    public static IShaderExt shaderExt(Shader shader) {
        return new ShaderExt(shader);
    }

    public static IRenderNodeExt renderNodeExt(RenderNode node) {
        return new RenderNodeExt(node);
    }

    public static ITypefaceExt typefaceExt(Typeface typeface) {
        return new TypefaceExt(typeface);
    }

    public static IAdaptiveIconDrawableExt adaptiveIconExt(AdaptiveIconDrawable drawable) {
        return new AdaptiveIconExt(drawable);
    }

    public static IOutlineExt outlineExt(Outline outline) {
        return new OutlineExt(outline);
    }

    public static IPathExt pathExt(Path path) {
        return new PathExt(path);
    }

    public static IPaintExt paintExt(Paint paint) {
        return new PaintExt(paint);
    }

    private static final class BitmapExt implements IBitmapExt {
        private boolean mAssetSource;
        private boolean mCalculatedColor;
        private int mColorState;
        private boolean mCanvasBaseBitmap;
        private boolean mViewSrc;
        private long mSkTime = -1L;
        private long mCompressStartTime;

        @Override
        public void compressEnd(int width, int height, int format, int quality) {
            mCompressStartTime = 0L;
        }

        @Override
        public void compressStart() {
            mCompressStartTime = System.nanoTime();
        }

        @Override
        public int getColorState() {
            return mColorState;
        }

        @Override
        public long getSkTime() {
            return mSkTime;
        }

        @Override
        public boolean hasCalculatedColor() {
            return mCalculatedColor;
        }

        @Override
        public boolean isAssetSource() {
            return mAssetSource;
        }

        @Override
        public boolean isCanvasBaseBitmap() {
            return mCanvasBaseBitmap;
        }

        @Override
        public boolean isViewSrc() {
            return mViewSrc;
        }

        @Override
        public void setColorState(int colorState) {
            mColorState = colorState;
        }

        @Override
        public void setHasCalculatedColor(boolean calculatedColor) {
            mCalculatedColor = calculatedColor;
        }

        @Override
        public void setIsAssetSource(boolean assetSource) {
            mAssetSource = assetSource;
        }

        @Override
        public void setIsCanvasBaseBitmap(boolean canvasBaseBitmap) {
            mCanvasBaseBitmap = canvasBaseBitmap;
        }

        @Override
        public void setIsViewSrc(boolean viewSrc) {
            mViewSrc = viewSrc;
        }

        @Override
        public void setSkTime(long skTime) {
            mSkTime = skTime;
        }
    }

    private static final class BitmapStaticExt implements IBitmapStaticExt {
        private int mTraceFlag = DEFAULT_TRACE_FLAG;
        private int mTraceBacktraceMaxLength = DEFAULT_TRACE_BACKTRACE_MAX_LENGTH;
        private int mTrackCreateThreshold = DEFAULT_TRACE_CREATE_THRESHOLD;
        private final ThreadLocal<Object> mIgnoreAllocation = new ThreadLocal<>();
        private final Object mIgnoreFlag = new Object();

        @Override
        public void clearIgnoreAllocation() {
            mIgnoreAllocation.remove();
        }

        @Override
        public Map getAllBitmapWithCreateInfo() {
            Map<Bitmap, BitmapCreateInfo> result = new HashMap<>();
            for (Bitmap bitmap : Bitmap.getAllBitmap()) {
                result.put(bitmap, new BitmapCreateInfo(Collections.emptyList(), 0L,
                        bitmap.getAllocationByteCount()));
            }
            return result;
        }

        @Override
        public Map getRedundancyBitmaps() {
            return Collections.emptyMap();
        }

        @Override
        public List getRedundancyWithCreateInfos() {
            return Collections.emptyList();
        }

        @Override
        public int getTraceBacktraceMaxLength() {
            return mTraceBacktraceMaxLength;
        }

        @Override
        public int getTraceFlag() {
            return mTraceFlag;
        }

        @Override
        public int getTrackCreateThreshold() {
            return mTrackCreateThreshold;
        }

        @Override
        public boolean isIgnoreAllocation(boolean clear) {
            boolean ignored = mIgnoreAllocation.get() == mIgnoreFlag;
            if (clear) {
                mIgnoreAllocation.remove();
            }
            return ignored;
        }

        @Override
        public void openTrace(int flag) {
            mTraceFlag = flag;
        }

        @Override
        public void setTraceBacktraceMaxLength(int length) {
            mTraceBacktraceMaxLength = length;
        }

        @Override
        public void setTrackCreateThreshold(int threshold) {
            mTrackCreateThreshold = threshold;
        }

        @Override
        public Bitmap wrapHardwareBufferWithoutAllocation(HardwareBuffer hardwareBuffer,
                ColorSpace colorSpace) {
            if (hardwareBuffer == null) {
                return null;
            }
            mIgnoreAllocation.set(mIgnoreFlag);
            try {
                return Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
            } finally {
                mIgnoreAllocation.remove();
            }
        }
    }

    private static final class BitmapFactoryExt implements IBitmapFactoryExt {
        private Bitmap mCachedBitmap;
        private int mCachedResId;

        @Override
        public Bitmap getBitmapCache(Resources resources, int resId,
                BitmapFactory.Options options) {
            if (mCachedBitmap != null && !mCachedBitmap.isRecycled()
                    && mCachedResId == resId) {
                return Bitmap.createBitmap(mCachedBitmap);
            }
            return null;
        }

        @Override
        public boolean isEnableBitmapCache() {
            return false;
        }

        @Override
        public void setBitmapCache(Bitmap bitmap, Resources resources, int resId) {
            mCachedBitmap = bitmap;
            mCachedResId = resId;
            if (bitmap != null) {
                bitmap.setResId(resId);
            }
        }
    }

    private static final class BaseCanvasExt implements IBaseCanvasExt {
        private final BaseCanvas mCanvas;
        private int mTransformType = TRANSFORM_FOREGROUND;
        private float mWeight = 1.5f;
        private int mViewAreaWidth;
        private int mViewAreaHeight;
        private int mOplusViewType;
        private Rect mClipChildRect;
        private OnCanvasDrawCallback mCanvasDrawCallback;

        BaseCanvasExt(BaseCanvas canvas) {
            mCanvas = canvas;
        }

        private Entity entity(Paint paint) {
            Entity entity = new Entity();
            entity.isDarkMode = false;
            entity.newPaint = paint;
            RealPaintState state = new RealPaintState();
            if (paint != null) {
                state.color = paint.getColor();
                state.colorFilter = paint.getColorFilter();
                Shader shader = paint.getShader();
                if (shader != null && shader.mShaderExt != null) {
                    state.shaderColors = shader.mShaderExt.getColorLongs();
                    state.composeShaderColors = shader.mShaderExt.getComposeShaderColor();
                }
                if (paint.getColorFilter() instanceof BlendModeColorFilter) {
                    state.colorFilterColor =
                            ((BlendModeColorFilter) paint.getColorFilter()).getColor();
                } else if (paint.getColorFilter() instanceof PorterDuffColorFilter) {
                    state.colorFilterColor =
                            ((PorterDuffColorFilter) paint.getColorFilter()).getColor();
                }
            }
            entity.realPaintState = state;
            return entity;
        }

        @Override
        public Entity changeArea(Paint paint, RectF rect) {
            return entity(paint);
        }

        @Override
        public Entity changeArea(Paint paint, RectF rect, Path path) {
            return entity(paint);
        }

        @Override
        public Entity changeBitmap(Paint paint, Bitmap bitmap, RectF rect) {
            return entity(paint);
        }

        @Override
        public int changeColor(int color) {
            return color;
        }

        @Override
        public int[] changeColors(int[] colors) {
            return colors;
        }

        @Override
        public Entity changePatch(NinePatch patch, Paint paint, RectF rect) {
            return entity(paint);
        }

        @Override
        public Entity changeText(Paint paint, String text) {
            return entity(paint);
        }

        @Override
        public Entity changeText(Paint paint, char[] text) {
            return entity(paint);
        }

        @Override
        public Rect drawBitmap(Bitmap bitmap, Rect src, Rect dst, Paint paint) {
            mCanvas.drawBitmap(bitmap, src, dst, paint);
            return dst;
        }

        @Override
        public void drawBitmap(Bitmap bitmap, float left, float top, Paint paint) {
            mCanvas.drawBitmap(bitmap, left, top, paint);
        }

        @Override
        public void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
            mCanvas.drawBitmap(bitmap, matrix, paint);
        }

        @Override
        public void drawBitmap(Bitmap bitmap, Rect src, RectF dst, Paint paint) {
            mCanvas.drawBitmap(bitmap, src, dst, paint);
        }

        @Override
        public void drawSmoothRoundRect(float left, float top, float right, float bottom,
                float rx, float ry, Paint paint) {
            mCanvas.drawRoundRect(left, top, right, bottom, rx, ry, paint);
        }

        @Override
        public void drawSmoothRoundRect(float left, float top, float right, float bottom,
                float rx, float ry, Paint paint, float weight) {
            mWeight = weight;
            mCanvas.drawRoundRect(left, top, right, bottom, rx, ry, paint);
        }

        @Override
        public void drawSmoothRoundRect16(float left, float top, float right, float bottom,
                float rx, float ry, Paint paint, float weight) {
            mWeight = weight;
            mCanvas.drawRoundRect(left, top, right, bottom, rx, ry, paint);
        }

        @Override
        public OnCanvasDrawCallback getCanvasDrawCallback() {
            return mCanvasDrawCallback;
        }

        @Override
        public Rect getClipChildRect() {
            return mClipChildRect;
        }

        @Override
        public int getHeight() {
            return mCanvas instanceof Canvas ? ((Canvas) mCanvas).getHeight()
                    : mViewAreaHeight;
        }

        @Override
        public int getOplusViewType() {
            return mOplusViewType;
        }

        @Override
        public RectF getRectF(float left, float top) {
            return new RectF(left, top, left, top);
        }

        @Override
        public RectF getRectF(float left, float top, float right, float bottom) {
            return new RectF(left, top, right, bottom);
        }

        @Override
        public RectF getRectF(Rect rect) {
            return rect == null ? new RectF() : new RectF(rect);
        }

        @Override
        public int getTransformType() {
            return mTransformType;
        }

        @Override
        public int getViewAreaHeight() {
            return mViewAreaHeight;
        }

        @Override
        public int getViewAreaWidth() {
            return mViewAreaWidth;
        }

        @Override
        public float getWeight() {
            return mWeight;
        }

        @Override
        public int getWidth() {
            return mCanvas instanceof Canvas ? ((Canvas) mCanvas).getWidth()
                    : mViewAreaWidth;
        }

        @Override
        public boolean isDarkMode() {
            return false;
        }

        @Override
        public boolean isHardwareAccelerated() {
            return mCanvas.isHardwareAccelerated();
        }

        @Override
        public void setCanvasDrawCallback(OnCanvasDrawCallback callback) {
            mCanvasDrawCallback = callback;
        }

        @Override
        public void setClipChildRect(Rect rect) {
            mClipChildRect = rect;
        }

        @Override
        public void setIsCanvasBaseBitmap(Bitmap bitmap, boolean value) {
            if (bitmap != null && bitmap.mBitmapExt != null) {
                bitmap.mBitmapExt.setIsCanvasBaseBitmap(value);
            }
        }

        @Override
        public void setOplusViewTypeLocked(int type) {
            mOplusViewType = type;
        }

        @Override
        public void setTransformType(int type) {
            mTransformType = type;
        }

        @Override
        public void setViewArea(int width, int height) {
            mViewAreaWidth = width;
            mViewAreaHeight = height;
        }
    }

    private static final class ShaderExt implements IShaderExt {
        private final Shader mShader;
        private long[] mColorLongs;
        private List mComposeShaderColor;

        ShaderExt(Shader shader) {
            mShader = shader;
        }

        @Override
        public long[] getColorLongs() {
            if (mColorLongs != null) {
                return mColorLongs;
            }
            if (mShader instanceof LinearGradient) {
                return ((LinearGradient) mShader).getWrapper().getColorLongs();
            }
            if (mShader instanceof RadialGradient) {
                return ((RadialGradient) mShader).getWrapper().getColorLongs();
            }
            if (mShader instanceof SweepGradient) {
                return ((SweepGradient) mShader).getWrapper().getColorLongs();
            }
            return new long[0];
        }

        @Override
        public List getComposeShaderColor() {
            return mComposeShaderColor != null ? mComposeShaderColor
                    : Collections.emptyList();
        }

        @Override
        public void setColors(long[] colors) {
            mColorLongs = colors;
            if (mShader instanceof LinearGradient) {
                ((LinearGradient) mShader).getWrapper().setColorLongs(colors);
            } else if (mShader instanceof RadialGradient) {
                ((RadialGradient) mShader).getWrapper().setColorLongs(colors);
            } else if (mShader instanceof SweepGradient) {
                ((SweepGradient) mShader).getWrapper().setColorLongs(colors);
            }
        }

        @Override
        public void setComposeShaderColor(List colors) {
            mComposeShaderColor = colors;
        }
    }

    private static final class RenderNodeExt implements IRenderNodeExt {
        private final RenderNode mNode;
        private float mBackdropAlpha;
        private int mUsageForceDarkAlgorithmType;

        RenderNodeExt(RenderNode node) {
            mNode = node;
        }

        @Override
        public float getBackdropAlpha() {
            return mBackdropAlpha;
        }

        @Override
        public boolean setBackdropAlpha(float alpha) {
            boolean changed = mBackdropAlpha != alpha;
            mBackdropAlpha = alpha;
            return changed;
        }

        @Override
        public boolean setBackdropRenderEffectWithMode(RenderEffect effect, int mode) {
            return mNode.setBackdropRenderEffect(effect, mode);
        }

        @Override
        public void setUsageForceDarkAlgorithmType(int type) {
            mUsageForceDarkAlgorithmType = type;
        }
    }

    private static final class TypefaceExt implements ITypefaceExt {
        private final Typeface mTypeface;
        private boolean mSystemTypeface;

        TypefaceExt(Typeface typeface) {
            mTypeface = typeface;
        }

        @Override
        public ArrayList appendGlobalFontFallbackFamilies(ArrayList families, int style) {
            return families;
        }

        @Override
        public Typeface getTypeface() {
            return mTypeface;
        }

        @Override
        public boolean isSystemTypeface() {
            return mSystemTypeface;
        }

        @Override
        public Typeface replaceSysSans(Typeface typeface, String family) {
            return typeface != null ? typeface : mTypeface;
        }

        @Override
        public void setSystemTypeface(boolean systemTypeface) {
            mSystemTypeface = systemTypeface;
        }
    }

    private static final class AdaptiveIconExt implements IAdaptiveIconDrawableExt {
        private final AdaptiveIconDrawable mDrawable;

        AdaptiveIconExt(AdaptiveIconDrawable drawable) {
            mDrawable = drawable;
        }

        @Override
        public AdaptiveIconDrawable getAdaptiveIconDrawable() {
            return mDrawable;
        }

        @Override
        public float getForegroundScalePercent() {
            return 1f;
        }

        @Override
        public Path hookGetIconMask() {
            return mDrawable.getIconMask();
        }
    }

    private static final class OutlineExt implements IOutlineExt {
        private final Outline mOutline;
        private float mWeight = 1.5f;
        private boolean mSmooth;
        private boolean mFullSmooth;

        OutlineExt(Outline outline) {
            mOutline = outline;
        }

        @Override
        public boolean getFullSmooth() {
            return mFullSmooth;
        }

        @Override
        public boolean getSmooth() {
            return mSmooth;
        }

        @Override
        public float getWeight() {
            return mWeight;
        }

        @Override
        public void reset() {
            mSmooth = false;
            mFullSmooth = false;
            mWeight = 1.5f;
        }

        @Override
        public void setSmoothRoundRect(int left, int top, int right, int bottom,
                float radius) {
            mSmooth = true;
            mOutline.setRoundRect(left, top, right, bottom, radius);
        }

        @Override
        public void setSmoothRoundRect(int left, int top, int right, int bottom,
                float radius, float weight) {
            mWeight = weight;
            setSmoothRoundRect(left, top, right, bottom, radius);
        }

        @Override
        public void setSmoothRoundRect16(int left, int top, int right, int bottom,
                float radius, float weight) {
            mFullSmooth = true;
            setSmoothRoundRect(left, top, right, bottom, radius, weight);
        }

        @Override
        public void setWeight(float weight) {
            mWeight = weight;
        }
    }

    private static final class PathExt implements IPathExt {
        private final Path mPath;
        private float mWeight = 1.5f;
        private boolean mAddArea;

        PathExt(Path path) {
            mPath = path;
        }

        @Override
        public void addSmoothRoundRect(float left, float top, float right, float bottom,
                float rx, float ry, float weight, Path.Direction direction) {
            mWeight = weight;
            mPath.addRoundRect(left, top, right, bottom, rx, ry, direction);
        }

        @Override
        public void addSmoothRoundRect(float left, float top, float right, float bottom,
                float rx, float ry, Path.Direction direction) {
            mPath.addRoundRect(left, top, right, bottom, rx, ry, direction);
        }

        @Override
        public void addSmoothRoundRect(RectF rect, float[] radii, Path.Direction direction,
                float weight) {
            mWeight = weight;
            mPath.addRoundRect(rect, radii, direction);
        }

        @Override
        public void addSmoothRoundRect16(float left, float top, float right, float bottom,
                float rx, float ry, float weight, Path.Direction direction) {
            addSmoothRoundRect(left, top, right, bottom, rx, ry, weight, direction);
        }

        @Override
        public void addSmoothRoundRect16(RectF rect, float[] radii, Path.Direction direction,
                float weight) {
            addSmoothRoundRect(rect, radii, direction, weight);
        }

        @Override
        public float getWeight() {
            return mWeight;
        }

        @Override
        public void hookAddRect() {
            mAddArea = true;
        }

        @Override
        public boolean isAddArea() {
            return mAddArea;
        }
    }

    private static final class PaintExt implements IPaintExt {
        private final Paint mPaint;
        private boolean mEnableCnEnMixLayout;
        private boolean mEnableCnEnMixSpaceSqueeze;
        private boolean mEnableGlyphStretch;
        private boolean mEnableBig5PunctuationSqueeze;
        private boolean mEnableCnPunctuationSqueeze;
        private boolean mMeasureBeforeLayout;
        private boolean mFLayoutEnable;
        private boolean mTextLineMeasureForBoringLayout;
        private boolean mCurrentTextNeedDoFBoringLayout;
        private int mCurrentMeasuredDataTextLength;

        PaintExt(Paint paint) {
            mPaint = paint;
        }

        @Override
        public Typeface flipTypeface(Typeface typeface) {
            return typeface;
        }

        @Override
        public boolean getEnableCnEnMixLayout() {
            return mEnableCnEnMixLayout;
        }

        @Override
        public boolean getEnableCnEnMixSpaceSqueeze() {
            return mEnableCnEnMixSpaceSqueeze;
        }

        @Override
        public boolean getEnableGlyphStretch() {
            return mEnableGlyphStretch;
        }

        @Override
        public boolean getIsEnableBig5PunctuationSqueeze() {
            return mEnableBig5PunctuationSqueeze;
        }

        @Override
        public boolean getIsEnableCnPunctuationSqueeze() {
            return mEnableCnPunctuationSqueeze;
        }

        @Override
        public boolean getIsMeasureBeforeLayout() {
            return mMeasureBeforeLayout;
        }

        @Override
        public String hookOnFontVariationSettingsChanged(String settings) {
            return settings;
        }

        @Override
        public boolean isCurrentTextNeedDoFBoringLayout() {
            return mCurrentTextNeedDoFBoringLayout;
        }

        @Override
        public boolean isEnableBoringLayoutEllipUseFLayout() {
            return mFLayoutEnable;
        }

        @Override
        public boolean isFLayoutEnable() {
            return mFLayoutEnable;
        }

        @Override
        public boolean isTextLineMeasureForBoringLayout() {
            return mTextLineMeasureForBoringLayout;
        }

        @Override
        public Typeface replaceTypefaceWithVariation(Typeface typeface, Paint paint) {
            return typeface;
        }

        @Override
        public void setCurrentMeasuredDataTextLength(int length) {
            mCurrentMeasuredDataTextLength = length;
        }

        @Override
        public void setCurrentTextNeedDoFBoringLayout(boolean need) {
            mCurrentTextNeedDoFBoringLayout = need;
        }

        @Override
        public void setEnableCnEnMixLayout(boolean enable) {
            mEnableCnEnMixLayout = enable;
        }

        @Override
        public void setEnableCnEnMixSpaceSqueeze(boolean enable) {
            mEnableCnEnMixSpaceSqueeze = enable;
        }

        @Override
        public void setEnableGlyphStretch(boolean enable) {
            mEnableGlyphStretch = enable;
        }

        @Override
        public void setFLayoutEnable(boolean enable) {
            mFLayoutEnable = enable;
        }

        @Override
        public void setIsEnableBig5PunctuationSqueeze(boolean enable) {
            mEnableBig5PunctuationSqueeze = enable;
        }

        @Override
        public void setIsEnableCnPunctuationSqueeze(boolean enable) {
            mEnableCnPunctuationSqueeze = enable;
        }

        @Override
        public void setIsMeasureBeforeLayout(boolean measure) {
            mMeasureBeforeLayout = measure;
        }

        @Override
        public void setTextLineMeasureForBoringLayout(boolean measure) {
            mTextLineMeasureForBoringLayout = measure;
        }
    }
}
