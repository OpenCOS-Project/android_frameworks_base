package android.text;

@android.annotation.Hide
public interface IStaticLayoutExt {
    default void dynamicLayoutUseEndClearDatas() {
    }
    default float getLayoutParaSpacingAdded(android.text.StaticLayout arg0, java.lang.Object arg1, boolean arg2, java.lang.CharSequence arg3, int arg4) {
        return 0f;
    }
    default boolean getUsedDynamicLayoutTextLayoutHelper() {
        return false;
    }
    default boolean lineNeedMultiply(boolean arg0, boolean arg1, boolean arg2, android.text.StaticLayout arg3) {
        return false;
    }
    default boolean lineShouldIncludeFontPad(boolean arg0, android.text.StaticLayout arg1) {
        return false;
    }
    default void setBuilderToTextJustificationHooks() {
    }
    default void setLayoutParaSpacingAdded(java.lang.Object arg0, float arg1) {
    }
    default void setTextJustificationHooks() {
    }
    default void setUsedDynamicLayoutTextLayoutHelper(android.graphics.text.OplusTextLayoutHelper arg0) {
    }
}
