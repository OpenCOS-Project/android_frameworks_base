package android.os;

/** @hide */
oneway interface IOplusGestureWithCoordsCallback {
    void onDealGesture(int gesture, String coords);
}
