package android.view;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;

/** @hide */
public class RenderNode {
    private float mAlpha = 1f;
    private int mAmbientShadowColor;
    private float mCameraDistance;
    private boolean mClipToBounds;
    private boolean mClipToOutline;
    private float mElevation;
    private boolean mHasOverlappingRendering = true;
    private Paint mLayerPaint;
    private int mLayerType;
    private int mLeft;
    private int mTop;
    private int mRight;
    private int mBottom;
    private Outline mOutline;
    private float mPivotX;
    private float mPivotY;
    private float mRotation;
    private float mRotationX;
    private float mRotationY;
    private float mScaleX = 1f;
    private float mScaleY = 1f;
    private int mSpotShadowColor;
    private float mTranslationX;
    private float mTranslationY;

    public static RenderNode create(String name, View view) {
        return new RenderNode();
    }

    public void destroyDisplayListData() {
    }

    public void discardDisplayList() {
    }

    public void end(DisplayListCanvas canvas) {
    }

    public float getAlpha() {
        return mAlpha;
    }

    public int getAmbientShadowColor() {
        return mAmbientShadowColor;
    }

    public float getCameraDistance() {
        return mCameraDistance;
    }

    public boolean getClipToOutline() {
        return mClipToOutline;
    }

    public float getElevation() {
        return mElevation;
    }

    public void getInverseMatrix(Matrix matrix) {
        matrix.reset();
    }

    public void getMatrix(Matrix matrix) {
        matrix.reset();
    }

    public float getPivotX() {
        return mPivotX;
    }

    public float getPivotY() {
        return mPivotY;
    }

    public float getRotation() {
        return mRotation;
    }

    public float getRotationX() {
        return mRotationX;
    }

    public float getRotationY() {
        return mRotationY;
    }

    public float getScaleX() {
        return mScaleX;
    }

    public float getScaleY() {
        return mScaleY;
    }

    public int getSpotShadowColor() {
        return mSpotShadowColor;
    }

    public float getTranslationX() {
        return mTranslationX;
    }

    public float getTranslationY() {
        return mTranslationY;
    }

    public boolean hasOverlappingRendering() {
        return mHasOverlappingRendering;
    }

    public boolean isValid() {
        return true;
    }

    public boolean offsetLeftAndRight(int offset) {
        mLeft += offset;
        mRight += offset;
        return true;
    }

    public boolean offsetTopAndBottom(int offset) {
        mTop += offset;
        mBottom += offset;
        return true;
    }

    public boolean setAlpha(float alpha) {
        mAlpha = alpha;
        return true;
    }

    public boolean setAmbientShadowColor(int color) {
        mAmbientShadowColor = color;
        return true;
    }

    public boolean setCameraDistance(float distance) {
        mCameraDistance = distance;
        return true;
    }

    public boolean setClipToBounds(boolean clipToBounds) {
        mClipToBounds = clipToBounds;
        return true;
    }

    public boolean setClipToOutline(boolean clipToOutline) {
        mClipToOutline = clipToOutline;
        return true;
    }

    public boolean setElevation(float elevation) {
        mElevation = elevation;
        return true;
    }

    public boolean setHasOverlappingRendering(boolean hasOverlappingRendering) {
        mHasOverlappingRendering = hasOverlappingRendering;
        return true;
    }

    public boolean setLayerPaint(Paint paint) {
        mLayerPaint = paint;
        return true;
    }

    public boolean setLayerType(int layerType) {
        mLayerType = layerType;
        return true;
    }

    public boolean setLeftTopRightBottom(int left, int top, int right, int bottom) {
        mLeft = left;
        mTop = top;
        mRight = right;
        mBottom = bottom;
        return true;
    }

    public boolean setOutline(Outline outline) {
        mOutline = outline;
        return true;
    }

    public boolean setPivotX(float pivotX) {
        mPivotX = pivotX;
        return true;
    }

    public boolean setPivotY(float pivotY) {
        mPivotY = pivotY;
        return true;
    }

    public boolean setRotation(float rotation) {
        mRotation = rotation;
        return true;
    }

    public boolean setRotationX(float rotationX) {
        mRotationX = rotationX;
        return true;
    }

    public boolean setRotationY(float rotationY) {
        mRotationY = rotationY;
        return true;
    }

    public boolean setScaleX(float scaleX) {
        mScaleX = scaleX;
        return true;
    }

    public boolean setScaleY(float scaleY) {
        mScaleY = scaleY;
        return true;
    }

    public boolean setSpotShadowColor(int color) {
        mSpotShadowColor = color;
        return true;
    }

    public boolean setTranslationX(float translationX) {
        mTranslationX = translationX;
        return true;
    }

    public boolean setTranslationY(float translationY) {
        mTranslationY = translationY;
        return true;
    }

    public DisplayListCanvas start(int width, int height) {
        return new DisplayListCanvas();
    }
}
