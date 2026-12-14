package android.os.vibrator;

@android.annotation.Hide
public interface IVibrationEffectSegmentExt {
    default android.os.vibrator.VibrationEffectSegment createExtendedEffect(android.os.Parcel arg0) {
        return null;
    }
}
