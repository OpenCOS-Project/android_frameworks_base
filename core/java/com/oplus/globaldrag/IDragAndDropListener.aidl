package com.oplus.globaldrag;

/** @hide */
interface IDragAndDropListener {
    oneway void prePerformDrag(String arg0, in android.view.SurfaceControl arg1, in android.os.Bundle arg2, in android.content.ClipData arg3);
    void postPerformDrag();
    void preReportDropResult(String arg0, boolean arg1);
    void postReportDropResult();
    void postCancelDragAndDrop();
    void postEndDrag();
}
