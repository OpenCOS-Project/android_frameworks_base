package android.view;

@android.annotation.Hide
public interface IViewExt {
    int DRAG_FLAG_CUSTOM_CANCEL_ANIMATION = 1073741824;
    int DRAG_FLAG_CUSTOM_RETURN_ANIMATION = -2147483648;
    int LOG_LEVEL_DEBUG = 1;
    int LOG_LEVEL_VERBOSE = 2;
    int LOG_LEVEL_VERBOSE_ACTION = 21;
    int TYPE_FORCE_DARK_ALGORITHM_GOOGLE = 2;
    int TYPE_FORCE_DARK_ALGORITHM_OPLUS = 1;
    default void addRenderNode(android.graphics.RenderNode arg0) {
    }
    default int addViewExtractFlag(int arg0, int arg1) {
        return 0;
    }
    default void adjustImageViewLayerType(int arg0, int arg1) {
    }
    default void afterDraw(android.view.View arg0, android.graphics.Canvas arg1) {
    }
    default void afterLayout(android.view.View arg0) {
    }
    default void afterMeasure(android.view.View arg0) {
    }
    default void appendViewExtractInfo(android.view.View arg0, android.view.ViewStructure arg1) {
    }
    default void beforeDraw(android.view.View arg0, android.graphics.Canvas arg1) {
    }
    default int[] beforeLayout(android.view.View arg0, int arg1, int arg2, int arg3, int arg4) {
        return null;
    }
    default int[] beforeMeasure(android.view.View arg0, int arg1, int arg2) {
        return null;
    }
    default void beforePerformClick() {
    }
    default void beforeUpdateDisplayListIfDirty(android.view.View arg0) {
    }
    default void checkBoostAnimation(android.view.animation.Animation arg0) {
    }
    default void checkBoostBuildDrawingCache() {
    }
    default void checkBoostOnPerformClick(android.view.View.OnClickListener arg0) {
    }
    default void checkBoostTouchEvent(int arg0) {
    }
    default boolean checkCrossLayerEffect(int arg0) {
        return false;
    }
    default boolean checkMutiTouchView() {
        return false;
    }
    default void checkNeedBoostedPropertyAnimator(android.view.ViewPropertyAnimator arg0) {
    }
    default boolean checkScaleFactor(float arg0) {
        return false;
    }
    default void checkViewAlpha() {
    }
    default void checkViewCacheThread() {
    }
    default void clearMeasuredDimensionCallCount() {
    }
    default boolean debugWebViewDraw() {
        return false;
    }
    default boolean disableOnClick(android.view.View arg0, android.view.InputEvent arg1) {
        return false;
    }
    default void dispatchAttachedToWindow() {
    }
    default void dispatchDetachedFromWindow() {
    }
    default void dispatchTouchView(android.view.View arg0, android.view.MotionEvent arg1, boolean arg2) {
    }
    default boolean drawWithMirrorModeIfNeeded(android.graphics.Canvas arg0) {
        return false;
    }
    default void extractViewInfo(android.view.View arg0, android.os.Bundle arg1) {
    }
    default void forceEndAnimators() {
    }
    default float getBackdropAlpha() {
        return 0f;
    }
    default android.graphics.Bitmap getColorCustomDrawingCache(android.graphics.Rect arg0, int arg1) {
        return null;
    }
    default int getCrudeState() {
        return 0;
    }
    default boolean getDisposedByAdMonitor() {
        return false;
    }
    default void getDrawableRenderNode(android.view.View arg0, android.graphics.Canvas arg1) {
    }
    default int getExtraLayoutBottom() {
        return 0;
    }
    default int getExtraLayoutLeft() {
        return 0;
    }
    default int getExtraLayoutRight() {
        return 0;
    }
    default int getExtraLayoutTop() {
        return 0;
    }
    default boolean getHasCalledMeasuredDimension() {
        return false;
    }
    default int getOplusViewType() {
        return 0;
    }
    default int getOriginWebSettingForceDark() {
        return 0;
    }
    default java.lang.CharSequence getRealClassName(android.view.accessibility.AccessibilityNodeInfo arg0) {
        return null;
    }
    default android.view.SurfaceControl.Transaction getSurfaceControlTransaction() {
        return null;
    }
    default float getTextViewDefaultLineMulti(java.lang.Object arg0, float arg1, float arg2) {
        return 0f;
    }
    default float getTextViewParaSpacing(java.lang.Object arg0) {
        return 0f;
    }
    default android.view.View getView() {
        return null;
    }
    default java.lang.Object getViewInfo() {
        return null;
    }
    default java.lang.String getViewInfoStr() {
        return null;
    }
    default android.view.IViewRootImplExt getViewRootImpl() {
        return null;
    }
    default android.view.SurfaceControl getViewRootSurfaceControl() {
        return null;
    }
    default boolean hasDrawnInSysProc() {
        return false;
    }
    default void hookAfterDispatchDraw(android.view.View arg0, android.graphics.Canvas arg1) {
    }
    default void hookAfterDrawCanvas(android.view.View arg0, android.graphics.Canvas arg1) {
    }
    default void hookAssignParent(android.view.ViewParent arg0) {
    }
    default boolean hookDispatchNestedScroll() {
        return false;
    }
    default void hookDragEnd() {
    }
    default void hookDragSurfaceControl(android.view.SurfaceControl arg0, android.view.View arg1, android.graphics.Point arg2) {
    }
    default void hookDrawBackground(android.view.View arg0, android.graphics.Canvas arg1) {
    }
    default boolean hookIsAutofillable() {
        return false;
    }
    default boolean hookIsTouchPressed() {
        return false;
    }
    default void hookOverScrollBy(int arg0, int arg1, int arg2, int arg3) {
    }
    default void hookPerformClick() {
    }
    default void hookRequestLayout() {
    }
    default android.view.ViewGroup.LayoutParams hookSetLayoutParams(android.view.View arg0, android.view.ViewGroup.LayoutParams arg1) {
        return null;
    }
    default int[] hookSetMeasureDimension(android.view.View arg0, int arg1, int arg2) {
        return null;
    }
    default void hookSizeChange(android.view.View arg0) {
    }
    default void hookStartDrag() {
    }
    default void hookStartDraw(android.view.View arg0, android.graphics.Canvas arg1) {
    }
    default void hookTextView(android.text.Layout arg0) {
    }
    default void hookUpdateDragShadow() {
    }
    default void ignoreSpecailViewDescendantInvalidated(android.view.ViewParent arg0) {
    }
    default void increaseMeasuredDimensionCallCount() {
    }
    default void initView() {
    }
    default void initViewExtract(android.view.View arg0) {
    }
    default void initViewHooks(android.content.res.Resources arg0) {
    }
    default boolean initialAwakenScrollBars() {
        return false;
    }
    default void inputLogDebug(java.lang.String arg0) {
    }
    default void inputLogError(java.lang.String arg0) {
    }
    default void invalidateParentCaches() {
    }
    default void invalidateViewProperty(boolean arg0, boolean arg1) {
    }
    default boolean invalidationPosted() {
        return false;
    }
    default boolean isClickDisabled() {
        return false;
    }
    default boolean isIgnoreSpecailViewDescendantInvalidated() {
        return false;
    }
    default boolean isInputDebugLogOn() {
        return false;
    }
    default boolean isInputErrorLogOn() {
        return false;
    }
    default boolean isInputResamplingEnabled(android.view.View arg0) {
        return false;
    }
    default boolean isOplusOSStyle() {
        return false;
    }
    default boolean isOplusStyle() {
        return false;
    }
    default boolean isPreventForTencentSystemBar(android.view.View arg0, android.content.Context arg1, int arg2) {
        return false;
    }
    default boolean isTagEnabled(long arg0) {
        return false;
    }
    default boolean isViewExtract(int arg0) {
        return false;
    }
    default boolean[] isVisibleToUserIgnoreRoot() {
        return null;
    }
    default boolean isVotePreferredTagEnabled(long arg0) {
        return false;
    }
    default void logEvent(int arg0, java.lang.String arg1, android.view.InputEvent arg2, java.lang.String arg3) {
    }
    default void markOnFocusChange(boolean arg0, boolean arg1, android.view.View arg2) {
    }
    default void markOnInvalidate() {
    }
    default void markOnRequestLayout() {
    }
    default void markOnViewVisChange(int arg0) {
    }
    default void modifyOutShadowMetricsIfNeeded(android.content.Context arg0, android.graphics.Point arg1, android.graphics.Point arg2) {
    }
    default void motionEventHandledByApp(android.view.MotionEvent arg0) {
    }
    default boolean needAdjustChildLocalHit(java.lang.String arg0) {
        return false;
    }
    default boolean needAdjustTextCheck(java.lang.String arg0) {
        return false;
    }
    default boolean needEnforceWindowFocus(java.lang.String arg0) {
        return false;
    }
    default void offsetLeftAndRight(int arg0) {
    }
    default void offsetTopAndBottom(int arg0) {
    }
    default void onEventHandled(java.lang.Object arg0, android.view.MotionEvent arg1) {
    }
    default void onGetBottomFrame() {
    }
    default void onGetLeftFrame() {
    }
    default void onGetRightFrame() {
    }
    default void onGetTopFrame() {
    }
    default void onLayoutBegin() {
    }
    default void onLayoutEnd() {
    }
    default void onScrollBarFadeEnd() {
    }
    default void onScrollBarFadeStart(int arg0) {
    }
    default void onScrollChangedHook(int arg0, int arg1, int arg2, int arg3) {
    }
    default void onTouchEvent(android.view.MotionEvent arg0) {
    }
    default void performClick() {
    }
    default void postInvalidateIfNeeded(android.widget.ScrollBarDrawable arg0, android.view.IScrollabilityCacheWrapper arg1, int arg2) {
    }
    default void postUpdateDisplayListIfDirty(android.view.View arg0) {
    }
    default void preUpdateDisplayListIfDirty(android.view.View arg0) {
    }
    default void removeRenderNode(android.graphics.RenderNode arg0) {
    }
    default void resetDisplayList() {
    }
    default boolean resetScrollBarAlphaIfNeeded(android.widget.ScrollBarDrawable arg0) {
        return false;
    }
    default void setBackdropAlpha(float arg0) {
    }
    default boolean setBackdropRenderEffect(android.graphics.RenderEffect arg0) {
        return false;
    }
    default void setBackdropRenderEffectWithMode(android.graphics.RenderEffect arg0, int arg1) {
    }
    default void setContentDescriptionForField(android.view.accessibility.AccessibilityNodeInfo arg0) {
    }
    default void setCrossLayerEffect(boolean arg0) {
    }
    default void setCrudeState(int arg0) {
    }
    default void setDisposedByAdMonitor(boolean arg0) {
    }
    default void setDrawnInSysProc() {
    }
    default void setExtraLayoutBottom(android.view.IViewExt.ExtraLayoutCallback arg0) {
    }
    default void setExtraLayoutLeft(android.view.IViewExt.ExtraLayoutCallback arg0) {
    }
    default void setExtraLayoutRight(android.view.IViewExt.ExtraLayoutCallback arg0) {
    }
    default void setExtraLayoutTop(android.view.IViewExt.ExtraLayoutCallback arg0) {
    }
    default void setGetBottomListener(android.view.IViewExt.OnGetFrameListener arg0) {
    }
    default void setGetLeftListener(android.view.IViewExt.OnGetFrameListener arg0) {
    }
    default void setGetRightListener(android.view.IViewExt.OnGetFrameListener arg0) {
    }
    default void setGetTopListener(android.view.IViewExt.OnGetFrameListener arg0) {
    }
    default void setKeepMeasureSpec(boolean arg0) {
    }
    default void setLayout(android.text.Layout arg0) {
    }
    default void setLifecycleListener(android.view.IViewExt.IViewLifecycleListener arg0) {
    }
    default void setOplusResampleTouch(boolean arg0) {
    }
    default void setOplusViewTypeLocked(int arg0) {
    }
    default void setOriginWebSettingForceDark(int arg0) {
    }
    default void setOverrideLightSourceGeometry(float arg0, float arg1, float arg2, float arg3, float arg4) {
    }
    default void setRealClassName(java.lang.CharSequence arg0, android.view.accessibility.AccessibilityNodeInfo arg1) {
    }
    default void setScaleFactor(float arg0) {
    }
    default void setScaleFactorEffect(android.graphics.RenderEffect arg0) {
    }
    default void setScrollXForColor(int arg0) {
    }
    default void setScrollYForColor(int arg0) {
    }
    default void setSkipFirstFrameDraw(boolean arg0) {
    }
    default void setUsageForceDarkAlgorithmType(int arg0) {
    }
    default void setViewAlphaByRt(float arg0) {
    }
    default boolean shouldFilterByMultiSearch(android.content.res.Resources arg0) {
        return false;
    }
    default boolean shouldKeepMeasureSpec() {
        return false;
    }
    default boolean shouldSkipFirstFrameDraw() {
        return false;
    }
    default boolean updateDragShadowBadge(android.view.View.DragShadowBuilder arg0, float arg1, float arg2, java.lang.String arg3, int arg4, java.lang.Runnable arg5, android.os.Bundle arg6) {
        return false;
    }
    public interface ExtraLayoutCallback {
        default int calculateExtraLayoutSpace() {
            return 0;
        }
    }
    public interface IViewLifecycleListener {
        default void onLayoutBegin() {
        }
        default void onLayoutEnd() {
        }
    }
    public interface OnGetFrameListener {
        default void onGetFrame() {
        }
    }
}
