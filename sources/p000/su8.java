package p000;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class su8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f32899m;

    /* JADX INFO: renamed from: n */
    public byte f32900n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ yu8 f32901o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ su8(yu8 yu8Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f32899m = b;
        this.f32901o = yu8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32899m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                long j = ((nq5) obj).f24231a;
                return new su8(this.f32901o, (nn1) obj2, (byte) 0).mo7w(dc9Var);
            default:
                return ((su8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f32899m;
        yu8 yu8Var = this.f32901o;
        switch (b) {
            case 0:
                return new su8(yu8Var, nn1Var, (byte) 0);
            default:
                return new su8(yu8Var, nn1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:89:0x01a5  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object ta1Var;
        Object c0699st;
        CharSequence text;
        int i;
        C0699st c0699st2;
        byte b = this.f32899m;
        ap1 ap1Var = ap1.f1423i;
        byte b2 = 1;
        yu8 yu8Var = this.f32901o;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                byte b3 = this.f32900n;
                if (b3 != 0) {
                    if (b3 == 1) {
                        yy4.m12769w(obj);
                    } else {
                        if (b3 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    return dc9Var;
                }
                yy4.m12769w(obj);
                this.f32900n = (byte) 1;
                if (yu8Var.m12740t(this) == ap1Var) {
                    return ap1Var;
                }
                ox5 ox5VarM12726f = yu8Var.m12726f();
                if (ox5VarM12726f != null) {
                    String str = (String) ox5VarM12726f.f26456i;
                    long j = ((dx8) ox5VarM12726f.f26457j).f6870a;
                    x46 x46Var = yu8Var.f42389i;
                    if (x46Var != null) {
                        this.f32900n = (byte) 2;
                        Object objM131d = ((a56) x46Var).m131d(str, j, this);
                        if (objM131d != ap1Var) {
                            objM131d = dc9Var;
                        }
                        if (objM131d == ap1Var) {
                            return ap1Var;
                        }
                    }
                }
                return dc9Var;
            default:
                byte b4 = this.f32900n;
                if (b4 == 0) {
                    yy4.m12769w(obj);
                    va1 va1Var = yu8Var.f42387g;
                    if (va1Var != null) {
                        this.f32900n = (byte) 1;
                        ClipData primaryClip = ((C0873xi) va1Var).f40340a.m2256k().getPrimaryClip();
                        ta1Var = primaryClip != null ? new ta1(primaryClip) : null;
                        if (ta1Var == ap1Var) {
                            return ap1Var;
                        }
                    }
                    return dc9Var;
                }
                if (b4 == 1) {
                    yy4.m12769w(obj);
                    ta1Var = obj;
                } else {
                    if (b4 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    c0699st = obj;
                }
                c0699st2 = (C0699st) c0699st;
                if (c0699st2 != null && yu8Var.m12728h()) {
                    C0624qt c0624qt = new C0624qt(f95.m3348p(yu8Var.m12732l(), yu8Var.m12732l().f3361a.f32825j.length()));
                    c0624qt.m8929a(c0699st2);
                    C0699st c0699stM8933e = c0624qt.m8933e();
                    C0699st c0699stM3347o = f95.m3347o(yu8Var.m12732l(), yu8Var.m12732l().f3361a.f32825j.length());
                    C0624qt c0624qt2 = new C0624qt(c0699stM8933e);
                    c0624qt2.m8929a(c0699stM3347o);
                    C0699st c0699stM8933e2 = c0624qt2.m8933e();
                    int length = c0699st2.f32825j.length() + dx8.m2614g(yu8Var.m12732l().f3362b);
                    yu8Var.f42383c.mo37c(yu8.m12721b(c0699stM8933e2, qr4.m8900c(length, length)));
                    yu8Var.m12738r(ee3.f7584i);
                    yu8Var.f42381a.f41656e = true;
                }
                return dc9Var;
                ta1 ta1Var2 = (ta1) ta1Var;
                if (ta1Var2 != null) {
                    this.f32900n = (byte) 2;
                    int i2 = 0;
                    ClipData.Item itemAt = ta1Var2.f33608a.getItemAt(0);
                    if (itemAt == null || (text = itemAt.getText()) == null) {
                        c0699st = null;
                    } else if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        annotationArr.getClass();
                        int length2 = annotationArr.length - 1;
                        if (length2 >= 0) {
                            int i3 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i3];
                                if (z14.m12812k(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned.getSpanStart(annotation);
                                    int spanEnd = spanned.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    Parcel parcelObtain = Parcel.obtain();
                                    byte[] bArrDecode = Base64.decode(value, i2);
                                    parcelObtain.unmarshall(bArrDecode, i2, bArrDecode.length);
                                    parcelObtain.setDataPosition(i2);
                                    long j2 = bc1.f2455i;
                                    long j3 = j2;
                                    long jM8963s = rx8.f31290c;
                                    long jM8963s2 = jM8963s;
                                    p13 p13Var = null;
                                    j13 j13Var = null;
                                    k13 k13Var = null;
                                    String string = null;
                                    kv0 kv0Var = null;
                                    ew8 ew8Var = null;
                                    ms8 ms8Var = null;
                                    g78 g78Var = null;
                                    while (true) {
                                        if (parcelObtain.dataAvail() > b2) {
                                            byte b5 = parcelObtain.readByte();
                                            if (b5 != b2) {
                                                i2 = i2;
                                                spanned = spanned;
                                                if (b5 == 2) {
                                                    if (parcelObtain.dataAvail() >= 5) {
                                                        byte b6 = parcelObtain.readByte();
                                                        long j4 = b6 == b2 ? 4294967296L : b6 == 2 ? 8589934592L : 0L;
                                                        jM8963s = sx8.m9962a(j4, 0L) ? rx8.f31290c : qu4.m8963s(parcelObtain.readFloat(), j4);
                                                        b2 = 1;
                                                    }
                                                } else if (b5 == 3) {
                                                    if (parcelObtain.dataAvail() >= 4) {
                                                        p13Var = new p13(parcelObtain.readInt());
                                                        b2 = 1;
                                                        i2 = i2;
                                                    }
                                                } else if (b5 == 4) {
                                                    b2 = 1;
                                                    if (parcelObtain.dataAvail() >= 1) {
                                                        byte b7 = parcelObtain.readByte();
                                                        j13 j13Var2 = new j13((b7 == 0 || b7 != 1) ? i2 : 1);
                                                        i2 = i2;
                                                        j13Var = j13Var2;
                                                        spanned = spanned;
                                                    }
                                                } else if (b5 != 5) {
                                                    if (b5 == 6) {
                                                        string = parcelObtain.readString();
                                                    } else if (b5 == 7) {
                                                        if (parcelObtain.dataAvail() >= 5) {
                                                            byte b8 = parcelObtain.readByte();
                                                            long j5 = b8 == 1 ? 4294967296L : b8 == 2 ? 8589934592L : 0L;
                                                            jM8963s2 = sx8.m9962a(j5, 0L) ? rx8.f31290c : qu4.m8963s(parcelObtain.readFloat(), j5);
                                                        }
                                                    } else if (b5 == 8) {
                                                        if (parcelObtain.dataAvail() >= 4) {
                                                            kv0Var = new kv0(parcelObtain.readFloat());
                                                            b2 = 1;
                                                            spanned = spanned;
                                                        }
                                                    } else if (b5 == 9) {
                                                        if (parcelObtain.dataAvail() >= 8) {
                                                            ew8Var = new ew8(parcelObtain.readFloat(), parcelObtain.readFloat());
                                                            b2 = 1;
                                                            i2 = i2;
                                                        }
                                                    } else if (b5 == 10) {
                                                        if (parcelObtain.dataAvail() >= 8) {
                                                            int i4 = bc1.f2456j;
                                                            long j6 = parcelObtain.readLong();
                                                            long j7 = j6 & 63;
                                                            if (j7 >= 16) {
                                                                j6 = (j6 & (-64)) | (j7 + 1);
                                                            }
                                                            j3 = j6;
                                                        }
                                                    } else if (b5 != 11) {
                                                        if (b5 == 12) {
                                                            if (parcelObtain.dataAvail() >= 20) {
                                                                int i5 = bc1.f2456j;
                                                                long j8 = parcelObtain.readLong();
                                                                long j9 = j8 & 63;
                                                                if (j9 >= 16) {
                                                                    j8 = (j8 & (-64)) | (j9 + 1);
                                                                }
                                                                g78Var = new g78(j8, (((long) Float.floatToRawIntBits(parcelObtain.readFloat())) << 32) | (((long) Float.floatToRawIntBits(parcelObtain.readFloat())) & 4294967295L), parcelObtain.readFloat());
                                                            }
                                                        }
                                                        b2 = 1;
                                                    } else if (parcelObtain.dataAvail() >= 4) {
                                                        int i6 = parcelObtain.readInt();
                                                        int i7 = (i6 & 2) != 0 ? 1 : i2;
                                                        int i8 = (i6 & 1) != 0 ? 1 : i2;
                                                        ms8 ms8Var2 = ms8.f22728c;
                                                        if (i7 != 0) {
                                                            ms8 ms8Var3 = ms8.f22729d;
                                                            if (i8 != 0) {
                                                                List listM13005E = zl5.m13005E(ms8Var3, ms8Var2);
                                                                Integer numValueOf = Integer.valueOf(i2);
                                                                int size = listM13005E.size();
                                                                for (int i9 = i2; i9 < size; i9++) {
                                                                    numValueOf = Integer.valueOf(numValueOf.intValue() | ((ms8) listM13005E.get(i9)).f22730a);
                                                                }
                                                                ms8Var2 = new ms8(numValueOf.intValue());
                                                            } else {
                                                                ms8Var = ms8Var3;
                                                            }
                                                        } else {
                                                            ms8Var = i8 == 0 ? ms8.f22727b : ms8Var2;
                                                        }
                                                    }
                                                    b2 = 1;
                                                } else if (parcelObtain.dataAvail() >= 1) {
                                                    byte b9 = parcelObtain.readByte();
                                                    if (b9 == 0) {
                                                        i = i2;
                                                    } else if (b9 == 1) {
                                                        i = 65535;
                                                    } else if (b9 == 3) {
                                                        i = 2;
                                                    } else if (b9 == 2) {
                                                        i = 1;
                                                    } else {
                                                        i = i2;
                                                    }
                                                    k13Var = new k13(i);
                                                    b2 = 1;
                                                    spanned = spanned;
                                                }
                                            } else if (parcelObtain.dataAvail() >= 8) {
                                                int i10 = bc1.f2456j;
                                                long j10 = parcelObtain.readLong();
                                                long j11 = j10 & 63;
                                                if (j11 >= 16) {
                                                    j10 = (j10 & (-64)) | (j11 + 1);
                                                }
                                                j2 = j10;
                                            }
                                        }
                                        i2 = i2;
                                        spanned = spanned;
                                    }
                                    arrayList.add(new C0662rt(spanStart, spanEnd, new ff8(j2, jM8963s, p13Var, j13Var, k13Var, null, string, jM8963s2, kv0Var, ew8Var, null, j3, ms8Var, g78Var, 49152)));
                                } else {
                                    i2 = i2;
                                    spanned = spanned;
                                }
                                if (i3 != length2) {
                                    i3++;
                                    i2 = i2;
                                    spanned = spanned;
                                    b2 = 1;
                                }
                            }
                        } else {
                            i2 = 0;
                        }
                        c0699st = new C0699st(i2, text.toString(), arrayList);
                    } else {
                        c0699st = new C0699st(text.toString());
                    }
                    if (c0699st == ap1Var) {
                        return ap1Var;
                    }
                    c0699st2 = (C0699st) c0699st;
                    if (c0699st2 != null) {
                        C0624qt c0624qt3 = new C0624qt(f95.m3348p(yu8Var.m12732l(), yu8Var.m12732l().f3361a.f32825j.length()));
                        c0624qt3.m8929a(c0699st2);
                        C0699st c0699stM8933e3 = c0624qt3.m8933e();
                        C0699st c0699stM3347o2 = f95.m3347o(yu8Var.m12732l(), yu8Var.m12732l().f3361a.f32825j.length());
                        C0624qt c0624qt4 = new C0624qt(c0699stM8933e3);
                        c0624qt4.m8929a(c0699stM3347o2);
                        C0699st c0699stM8933e4 = c0624qt4.m8933e();
                        int length3 = c0699st2.f32825j.length() + dx8.m2614g(yu8Var.m12732l().f3362b);
                        yu8Var.f42383c.mo37c(yu8.m12721b(c0699stM8933e4, qr4.m8900c(length3, length3)));
                        yu8Var.m12738r(ee3.f7584i);
                        yu8Var.f42381a.f41656e = true;
                    }
                }
                return dc9Var;
        }
    }
}
