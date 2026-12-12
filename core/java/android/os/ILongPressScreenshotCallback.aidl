package android.os;

/** @hide */
interface ILongPressScreenshotCallback {
    oneway void deliverPointers(in android.view.MotionEvent arg0);
}
