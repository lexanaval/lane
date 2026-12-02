package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tr7 {

    /* JADX INFO: renamed from: a */
    public final byte f34579a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tr7(int i) {
        this.f34579a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tr7) {
            return this.f34579a == ((tr7) obj).f34579a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f34579a);
    }

    public final String toString() {
        byte b = this.f34579a;
        if (b == 0) {
            return "Button";
        }
        if (b == 1) {
            return "Checkbox";
        }
        if (b == 2) {
            return "Switch";
        }
        if (b == 3) {
            return "RadioButton";
        }
        if (b == 4) {
            return "Tab";
        }
        if (b == 5) {
            return "Image";
        }
        if (b == 6) {
            return "DropdownList";
        }
        if (b == 7) {
            return "Picker";
        }
        return b == 8 ? "Carousel" : "Unknown";
    }
}
