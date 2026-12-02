package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qc7 {

    /* JADX INFO: renamed from: a */
    public final String f28624a;

    /* JADX INFO: renamed from: b */
    public final String f28625b;

    public qc7(String str, String str2) {
        this.f28624a = str;
        this.f28625b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc7)) {
            return false;
        }
        qc7 qc7Var = (qc7) obj;
        return this.f28624a.equals(qc7Var.f28624a) && this.f28625b.equals(qc7Var.f28625b);
    }

    public final int hashCode() {
        return this.f28625b.hashCode() + (this.f28624a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("PushNotificationKey(recipientLaneId=", this.f28624a, ", notificationId=", this.f28625b, ")");
    }
}
