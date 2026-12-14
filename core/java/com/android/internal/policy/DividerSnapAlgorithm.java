package com.android.internal.policy;

@android.annotation.Hide
public class DividerSnapAlgorithm {
    private static final int MIN_DISMISS_VELOCITY_DP_PER_SECOND = 600;
    private static final int MIN_FLING_VELOCITY_DP_PER_SECOND = 400;
    private static final int SNAP_FIXED_RATIO = 1;
    private static final int SNAP_MODE_16_9 = 0;
    private static final int SNAP_MODE_MINIMIZED = 3;
    private static final int SNAP_ONLY_1_1 = 2;
    private com.android.internal.policy.DividerSnapAlgorithm.SnapTarget mDismissEndTarget;
    private com.android.internal.policy.DividerSnapAlgorithm.SnapTarget mDismissStartTarget;
    private int mDisplayHeight;
    private int mDisplayWidth;
    private int mDividerSize;
    private com.android.internal.policy.IDividerSnapAlgorithmExt mDividerSnapAlgorithmExt;
    private com.android.internal.policy.DividerSnapAlgorithm.SnapTarget mFirstSplitTarget;
    private float mFixedRatio;
    private boolean mFreeSnapMode;
    private android.graphics.Rect mInsets;
    private boolean mIsHorizontalDivision;
    private com.android.internal.policy.DividerSnapAlgorithm.SnapTarget mLastSplitTarget;
    private com.android.internal.policy.DividerSnapAlgorithm.SnapTarget mMiddleTarget;
    private float mMinDismissVelocityPxPerSecond;
    private float mMinFlingVelocityPxPerSecond;
    private int mMinimalSizeResizableTask;
    private android.content.res.Resources mResources;
    private int mSnapMode;
    private java.util.ArrayList mTargets;
    private int mTaskHeightInMinimizedMode;
    public DividerSnapAlgorithm(android.content.res.Resources arg0, int arg1, int arg2, int arg3, boolean arg4, android.graphics.Rect arg5) {
    }
    public DividerSnapAlgorithm(android.content.res.Resources arg0, int arg1, int arg2, int arg3, boolean arg4, android.graphics.Rect arg5, int arg6) {
    }
    public DividerSnapAlgorithm(android.content.res.Resources arg0, int arg1, int arg2, int arg3, boolean arg4, android.graphics.Rect arg5, int arg6, boolean arg7, boolean arg8) {
    }
    private void addFixedDivisionTargets(boolean arg0, int arg1) {
    }
    private void addMiddleTarget(boolean arg0) {
    }
    private void addMinimizedTarget(boolean arg0, int arg1) {
    }
    private void addNonDismissingTargets(boolean arg0, int arg1, int arg2, int arg3) {
    }
    private void addRatio16_9Targets(boolean arg0, int arg1) {
    }
    private void calculateTargets(boolean arg0, int arg1) {
    }
    public static com.android.internal.policy.DividerSnapAlgorithm create(android.content.Context arg0, android.graphics.Rect arg1) {
        return null;
    }
    private int getEndInset() {
        return 0;
    }
    private int getStartInset() {
        return 0;
    }
    private void maybeAddTarget(int arg0, int arg1) {
    }
    private boolean shouldApplyFreeSnapMode(int arg0) {
        return false;
    }
    private com.android.internal.policy.DividerSnapAlgorithm.SnapTarget snap(int arg0, boolean arg1) {
        return null;
    }
    public float calculateDismissingFraction(int arg0) {
        return 0f;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget calculateNonDismissingSnapTarget(int arg0) {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget calculateSnapTarget(int arg0, float arg1) {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget calculateSnapTarget(int arg0, float arg1, boolean arg2) {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget cycleNonDismissTarget(com.android.internal.policy.DividerSnapAlgorithm.SnapTarget arg0, int arg1) {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget getClosestDismissTarget(int arg0) {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget getDismissEndTarget() {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget getDismissStartTarget() {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget getFirstSplitTarget() {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget getLastSplitTarget() {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget getMiddleTarget() {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget getNextTarget(com.android.internal.policy.DividerSnapAlgorithm.SnapTarget arg0) {
        return null;
    }
    public com.android.internal.policy.DividerSnapAlgorithm.SnapTarget getPreviousTarget(com.android.internal.policy.DividerSnapAlgorithm.SnapTarget arg0) {
        return null;
    }
    public boolean isFirstSplitTargetAvailable() {
        return false;
    }
    public boolean isLastSplitTargetAvailable() {
        return false;
    }
    public boolean isSplitScreenFeasible() {
        return false;
    }
    public boolean showMiddleSplitTargetForAccessibility() {
        return false;
    }
    public static class SnapTarget {
        public static final int FLAG_DISMISS_END = 2;
        public static final int FLAG_DISMISS_START = 1;
        public static final int FLAG_NONE = 0;
        private float distanceMultiplier;
        public int flag;
        public boolean isMiddleTarget;
        public int position;
        public int taskPosition;
        public SnapTarget(int arg0, int arg1, int arg2) {
        }
        public SnapTarget(int arg0, int arg1, int arg2, float arg3) {
        }
    }
}
