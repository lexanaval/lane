package p000;

import android.os.Build;
import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ft6 {

    /* JADX INFO: renamed from: a */
    public final List f9983a;

    /* JADX INFO: renamed from: b */
    public final h12 f9984b;

    /* JADX INFO: renamed from: c */
    public final int f9985c;

    /* JADX INFO: renamed from: d */
    public final int f9986d;

    /* JADX INFO: renamed from: e */
    public final int f9987e;

    /* JADX INFO: renamed from: f */
    public byte f9988f;

    /* JADX WARN: Code duplicated, block: B:49:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Multi-variable type inference failed */
    public ft6(List list, h12 h12Var) {
        MotionEvent motionEventM3663a;
        this.f9983a = list;
        this.f9984b = h12Var;
        int i = Build.VERSION.SDK_INT;
        int i2 = 0;
        byte b = 0;
        this.f9985c = (i < 29 || (motionEventM3663a = m3663a()) == null) ? 0 : motionEventM3663a.getClassification();
        MotionEvent motionEventM3663a2 = m3663a();
        this.f9986d = motionEventM3663a2 != null ? motionEventM3663a2.getButtonState() : 0;
        MotionEvent motionEventM3663a3 = m3663a();
        this.f9987e = motionEventM3663a3 != null ? motionEventM3663a3.getMetaState() : 0;
        MotionEvent motionEventM3663a4 = m3663a();
        if (motionEventM3663a4 != null) {
            byte b2 = i >= 34 && motionEventM3663a4.getClassification() == 3;
            byte b3 = i >= 34 && motionEventM3663a4.getClassification() == 5;
            int actionMasked = motionEventM3663a4.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case pv6.STRING_FIELD_NUMBER /* 5 */:
                                if (b2 == true) {
                                    b = 10;
                                } else if (b3 == true) {
                                    b = 7;
                                } else if (b3 != true) {
                                    b = 1;
                                } else {
                                    b = 8;
                                }
                                break;
                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                if (b2 == true) {
                                    b = 12;
                                } else if (b3 == true) {
                                    b = 9;
                                } else if (b3 != true) {
                                    b = 2;
                                } else {
                                    b = 8;
                                }
                                break;
                            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                                if (b2 == true) {
                                    b = 11;
                                } else if (b3 != true) {
                                    b = 3;
                                } else {
                                    b = 8;
                                }
                                break;
                            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                                b = 6;
                                break;
                            case 9:
                                b = 4;
                                break;
                            case 10:
                                b = 5;
                                break;
                        }
                    } else if (b2 == true) {
                        b = 11;
                    } else if (b3 != true) {
                        b = 8;
                    } else {
                        b = 3;
                    }
                } else if (b2 == true) {
                    b = 12;
                } else if (!b3 == true || b3 == true) {
                    b = 2;
                } else {
                    b = 9;
                }
            } else if (b2 == true) {
                b = 10;
            } else if (!b3 == true || b3 == true) {
                b = 1;
            } else {
                b = 7;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i2 < size) {
                    nt6 nt6Var = (nt6) list.get(i2);
                    if (cp4.m2039v(nt6Var)) {
                        b = 2;
                    } else if (cp4.m2037t(nt6Var)) {
                        b = 1;
                    } else {
                        i2++;
                    }
                } else {
                    b = 3;
                }
            }
        }
        this.f9988f = b;
    }

    /* JADX INFO: renamed from: a */
    public final MotionEvent m3663a() {
        h12 h12Var = this.f9984b;
        if (h12Var != null) {
            return (MotionEvent) ((d65) h12Var.f12039l).f5581k;
        }
        return null;
    }
}
