package android.telephony;

@android.annotation.Hide
public interface IPhoneNumberUtilsExt {
    default java.lang.String getNumberFromIntent(android.content.Intent arg0, android.content.Context arg1, java.lang.String arg2) {
        return null;
    }
    default java.lang.String stripSeparators(java.lang.String arg0) {
        return null;
    }
}
