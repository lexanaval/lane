package p000;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: lw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0442lw extends Exception {

    /* JADX INFO: renamed from: i */
    public final Status f20456i;

    public C0442lw(Status status) {
        int i = status.f4791i;
        String str = status.f4792j;
        str = str == null ? "" : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 2 + String.valueOf(str).length());
        sb.append(i);
        sb.append(": ");
        sb.append(str);
        super(sb.toString());
        this.f20456i = status;
    }
}
