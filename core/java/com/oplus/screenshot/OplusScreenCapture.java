package com.oplus.screenshot;

import android.os.Parcel;
import android.os.Parcelable;

/** @hide */
public class OplusScreenCapture {
    /** @hide */
    public static class DisplayCaptureArgs implements Parcelable {
        public static final Creator<DisplayCaptureArgs> CREATOR =
                new Creator<DisplayCaptureArgs>() {
            @Override
            public DisplayCaptureArgs createFromParcel(Parcel in) {
                return new DisplayCaptureArgs(in);
            }

            @Override
            public DisplayCaptureArgs[] newArray(int size) {
                return new DisplayCaptureArgs[size];
            }
        };

        public DisplayCaptureArgs() {
        }

        private DisplayCaptureArgs(Parcel in) {
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
        }
    }

    /** @hide */
    public static class LayerCaptureArgs implements Parcelable {
        public static final Creator<LayerCaptureArgs> CREATOR =
                new Creator<LayerCaptureArgs>() {
            @Override
            public LayerCaptureArgs createFromParcel(Parcel in) {
                return new LayerCaptureArgs(in);
            }

            @Override
            public LayerCaptureArgs[] newArray(int size) {
                return new LayerCaptureArgs[size];
            }
        };

        public LayerCaptureArgs() {
        }

        private LayerCaptureArgs(Parcel in) {
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
        }
    }

    /** @hide */
    public static class ScreenshotHardwareBuffer {
        public ScreenshotHardwareBuffer() {
        }
    }

    public com.oplus.screenshot.OplusScreenCapture.ScreenshotHardwareBuffer captureDisplay(com.oplus.screenshot.OplusScreenCapture.DisplayCaptureArgs arg0) {
        return null;
    }

    public com.oplus.screenshot.OplusScreenCapture.ScreenshotHardwareBuffer captureLayers(com.oplus.screenshot.OplusScreenCapture.LayerCaptureArgs arg0) {
        return null;
    }

    public static com.oplus.screenshot.OplusScreenCapture getInstance() {
        return null;
    }
}
