package android.view.autofill;

@android.annotation.Hide
public interface IAutofillManagerExt {
    default int hookActivityFinishingCommitReason(int arg0, boolean arg1) {
        return 0;
    }
    default boolean hookSaveOnFinish(android.view.autofill.IAutoFillManager arg0, boolean arg1) {
        return false;
    }
    default boolean hookShouldIncludeAllChildrenViewInAssistStructure(android.view.autofill.IAutoFillManager arg0) {
        return false;
    }
    default boolean hookShouldStartSession(android.content.Context arg0, android.view.autofill.AutofillManager.AutofillClient arg1, int arg2) {
        return false;
    }
}
