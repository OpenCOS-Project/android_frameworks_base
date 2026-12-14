package android.content.pm.parsing.component;

@android.annotation.Hide
public interface IParsedMainComponentExt {
    default int getFlags() {
        return 0;
    }
    default void init(android.content.pm.parsing.component.IParsedMainComponentExt arg0) {
    }
    default void init(android.os.Parcel arg0) {
    }
    default void setFlags(int arg0) {
    }
    default void writeToParcel(android.os.Parcel arg0, int arg1) {
    }
}
