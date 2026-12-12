package com.oplus.quickreply;

/** @hide */
interface IQuickReplyCallback {
    oneway void onFinishBindingQuickReplyService(boolean arg0);
    void onFinishSendingMsg(boolean arg0);
    void onFinishUnbindingQuickReplyService();
}
