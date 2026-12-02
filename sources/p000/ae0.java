package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ae0 extends ce0 {
    public static final Parcelable.Creator<ae0> CREATOR = new kz9((byte) 29);

    /* JADX INFO: renamed from: i */
    public final q2a f611i;

    /* JADX INFO: renamed from: j */
    public final q2a f612j;

    /* JADX INFO: renamed from: k */
    public final q2a f613k;

    /* JADX INFO: renamed from: l */
    public final String[] f614l;

    public ae0(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        tt4.m10387m(bArr);
        q2a q2aVarM8633j = q2a.m8633j(bArr.length, bArr);
        tt4.m10387m(bArr2);
        q2a q2aVarM8633j2 = q2a.m8633j(bArr2.length, bArr2);
        tt4.m10387m(bArr3);
        q2a q2aVarM8633j3 = q2a.m8633j(bArr3.length, bArr3);
        this.f611i = q2aVarM8633j;
        this.f612j = q2aVarM8633j2;
        this.f613k = q2aVarM8633j3;
        tt4.m10387m(strArr);
        this.f614l = strArr;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x013e A[Catch: b3a -> 0x0220, JSONException -> 0x028a, TRY_LEAVE, TryCatch #12 {JSONException -> 0x028a, blocks: (B:3:0x000a, B:4:0x0032, B:6:0x0035, B:8:0x003f, B:10:0x004a, B:9:0x0045, B:11:0x004d, B:12:0x0056, B:13:0x0060, B:15:0x0071, B:16:0x0079, B:17:0x0087, B:19:0x0099, B:20:0x00b7, B:22:0x00c6, B:24:0x00cf, B:26:0x00dc, B:27:0x00df, B:28:0x00e5, B:32:0x0107, B:38:0x012d, B:40:0x013e, B:23:0x00c9), top: B:149:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01af  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x0216  */
    /* JADX INFO: renamed from: b */
    public final JSONObject m258b() {
        c3a c3aVar;
        JSONObject jSONObject;
        byte[] bArrM3716B0;
        String[] strArr = this.f614l;
        q2a q2aVar = this.f613k;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("clientDataJSON", ds7.m2505x(this.f612j.m8635k()));
            jSONObject2.put("attestationObject", ds7.m2505x(q2aVar.m8635k()));
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < strArr.length; i++) {
                if (strArr[i].equals("cable")) {
                    jSONArray.put(i, "hybrid");
                } else {
                    jSONArray.put(i, strArr[i]);
                }
            }
            try {
                jSONObject2.put("transports", jSONArray);
                try {
                    try {
                        c3a c3aVar2 = (c3a) ((z2a) c3a.m1550e(q2aVar.m8635k()).m1552c(z2a.class)).f42773j.get(new a3a("authData"));
                        if (c3aVar2 != null) {
                            q2a q2aVar2 = ((w2a) c3aVar2.m1552c(w2a.class)).f38058i;
                            byte[] bArr = q2aVar2.f28279j;
                            ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(bArr, 0, q2aVar2.mo8297f()).asReadOnlyBuffer();
                            try {
                                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 32);
                                if ((byteBufferAsReadOnlyBuffer.get() & 64) != 0) {
                                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 4);
                                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 16);
                                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + byteBufferAsReadOnlyBuffer.getShort());
                                    try {
                                        try {
                                            int iPosition = byteBufferAsReadOnlyBuffer.position();
                                            int iM8632i = q2a.m8632i(iPosition, bArr.length, q2aVar2.mo8297f());
                                            e3a e3aVar = new e3a((iM8632i == 0 ? q2a.f28277k : new p2a(bArr, iPosition, iM8632i)).m8634h());
                                            try {
                                                c3a c3aVarM12772z = yy4.m12772z(e3aVar);
                                                try {
                                                    e3aVar.close();
                                                } catch (IOException unused) {
                                                }
                                                l1a l1aVar = ((z2a) c3aVarM12772z.m1552c(z2a.class)).f42773j;
                                                c3a c3aVar3 = (c3a) l1aVar.get(new y2a(3L));
                                                c3a c3aVar4 = (c3a) l1aVar.get(new y2a(1L));
                                                if (c3aVar3 == null || c3aVar4 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                try {
                                                    long j = ((y2a) c3aVar3.m1552c(y2a.class)).f41241i;
                                                    long j2 = ((y2a) c3aVar4.m1552c(y2a.class)).f41241i;
                                                    if (j2 == 1) {
                                                        c3aVar = (c3a) l1aVar.get(new y2a(-1L));
                                                        try {
                                                            if (c3aVar != null) {
                                                                throw new IllegalArgumentException("COSE key missing required fields");
                                                            }
                                                            long j3 = ((y2a) c3aVar.m1552c(y2a.class)).f41241i;
                                                            jSONObject = jSONObject2;
                                                            if (j2 != 2 && j3 == 1) {
                                                                c3a c3aVar5 = (c3a) l1aVar.get(new y2a(-2L));
                                                                c3a c3aVar6 = (c3a) l1aVar.get(new y2a(-3L));
                                                                if (c3aVar5 == null || c3aVar6 == null) {
                                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                                }
                                                                q2a q2aVar3 = ((w2a) c3aVar5.m1552c(w2a.class)).f38058i;
                                                                q2a q2aVar4 = ((w2a) c3aVar6.m1552c(w2a.class)).f38058i;
                                                                if (q2aVar3.f28279j.length != 32 || q2aVar4.f28279j.length != 32) {
                                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                                }
                                                                bArrM3716B0 = fy4.m3716B0(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), q2aVar3.m8635k(), q2aVar4.m8635k());
                                                            } else if (j2 == 1 || j3 != 6) {
                                                                bArrM3716B0 = null;
                                                            } else {
                                                                c3a c3aVar7 = (c3a) l1aVar.get(new y2a(-2L));
                                                                if (c3aVar7 == null) {
                                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                                }
                                                                q2a q2aVar5 = ((w2a) c3aVar7.m1552c(w2a.class)).f38058i;
                                                                if (q2aVar5.f28279j.length != 32) {
                                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                                }
                                                                bArrM3716B0 = fy4.m3716B0(Base64.decode("MCowBQYDK2VwAyEA", 0), q2aVar5.m8635k());
                                                            }
                                                        } catch (b3a e) {
                                                            e = e;
                                                        }
                                                        throw new IllegalArgumentException("COSE key ill-formed", e);
                                                    }
                                                    if (j2 == 2) {
                                                        j2 = 2;
                                                        c3aVar = (c3a) l1aVar.get(new y2a(-1L));
                                                        if (c3aVar != null) {
                                                            throw new IllegalArgumentException("COSE key missing required fields");
                                                        }
                                                        long j4 = ((y2a) c3aVar.m1552c(y2a.class)).f41241i;
                                                        jSONObject = jSONObject2;
                                                        if (j2 != 2) {
                                                            if (j2 == 1) {
                                                                bArrM3716B0 = null;
                                                            } else {
                                                                bArrM3716B0 = null;
                                                            }
                                                        } else if (j2 == 1) {
                                                            bArrM3716B0 = null;
                                                        } else {
                                                            bArrM3716B0 = null;
                                                        }
                                                        throw new IllegalArgumentException("COSE key ill-formed", e);
                                                    }
                                                    jSONObject = jSONObject2;
                                                    bArrM3716B0 = null;
                                                    JSONObject jSONObject3 = jSONObject;
                                                    jSONObject3.put("authenticatorData", ds7.m2505x(q2aVar2.m8635k()));
                                                    jSONObject3.put("publicKeyAlgorithm", j);
                                                    if (bArrM3716B0 != null) {
                                                        jSONObject3.put("publicKey", Base64.encodeToString(bArrM3716B0, 11));
                                                    }
                                                    return jSONObject3;
                                                } catch (b3a e2) {
                                                    e = e2;
                                                }
                                            } catch (Throwable th) {
                                                try {
                                                    try {
                                                        e3aVar.close();
                                                    } catch (b3a e3) {
                                                        e = e3;
                                                        throw new IllegalArgumentException("failed to parse COSE key", e);
                                                    }
                                                } catch (IOException unused2) {
                                                }
                                                try {
                                                    throw th;
                                                } catch (x2a e4) {
                                                    e = e4;
                                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                                }
                                            }
                                        } catch (b3a e5) {
                                            e = e5;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    } catch (x2a e6) {
                                        e = e6;
                                        throw new IllegalArgumentException("failed to parse COSE key", e);
                                    }
                                    b85.m943m("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                                    return null;
                                }
                                try {
                                    throw new IllegalArgumentException("authData does not include credential data");
                                } catch (IllegalArgumentException e7) {
                                    e = e7;
                                }
                            } catch (IllegalArgumentException e8) {
                                e = e8;
                            }
                            throw new IllegalArgumentException("ill-formed authenticator data", e);
                        }
                        try {
                            throw new IllegalArgumentException("attestation object missing authData");
                        } catch (b3a e9) {
                            e = e9;
                        }
                    } catch (b3a e10) {
                        e = e10;
                    }
                    throw new IllegalArgumentException("authData value has wrong type", e);
                } catch (b3a e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (x2a e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ae0)) {
            return false;
        }
        ae0 ae0Var = (ae0) obj;
        return sd5.m9716B(this.f611i, ae0Var.f611i) && sd5.m9716B(this.f612j, ae0Var.f612j) && sd5.m9716B(this.f613k, ae0Var.f613k);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.f611i})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f612j})), Integer.valueOf(Arrays.hashCode(new Object[]{this.f613k}))});
    }

    public final String toString() {
        j05 j05Var = new j05(getClass().getSimpleName(), (byte) 27);
        i2a i2aVar = k2a.f17207d;
        byte[] bArrM8635k = this.f611i.m8635k();
        j05Var.m5400E(i2aVar.m5981c(bArrM8635k.length, bArrM8635k), "keyHandle");
        byte[] bArrM8635k2 = this.f612j.m8635k();
        j05Var.m5400E(i2aVar.m5981c(bArrM8635k2.length, bArrM8635k2), "clientDataJSON");
        byte[] bArrM8635k3 = this.f613k.m8635k();
        j05Var.m5400E(i2aVar.m5981c(bArrM8635k3.length, bArrM8635k3), "attestationObject");
        j05Var.m5400E(Arrays.toString(this.f614l), "transports");
        return j05Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5876x(parcel, 2, this.f611i.m8635k());
        jt4.m5876x(parcel, 3, this.f612j.m8635k());
        jt4.m5876x(parcel, 4, this.f613k.m8635k());
        String[] strArr = this.f614l;
        if (strArr != null) {
            int iM5849E2 = jt4.m5849E(parcel, 5);
            parcel.writeStringArray(strArr);
            jt4.m5850F(parcel, iM5849E2);
        }
        jt4.m5850F(parcel, iM5849E);
    }
}
