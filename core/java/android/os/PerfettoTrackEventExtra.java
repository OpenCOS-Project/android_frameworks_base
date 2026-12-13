package android.os;

/** @hide */
public class PerfettoTrackEventExtra {
    public static class Builder {
        public Builder addArg(String name, String value) {
            return this;
        }

        public void emit() {
        }

        public Builder setFlow(long flowId) {
            return this;
        }

        public Builder setTerminatingFlow(long flowId) {
            return this;
        }
    }
}
