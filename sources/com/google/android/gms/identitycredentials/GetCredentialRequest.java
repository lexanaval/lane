package com.google.android.gms.identitycredentials;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import p000.AbstractC0745u1;
import p000.f0a;
import p000.jt4;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class GetCredentialRequest extends AbstractC0745u1 implements ReflectedParcelable {
    public static final Parcelable.Creator<GetCredentialRequest> CREATOR = new f0a((byte) 19);

    /* JADX INFO: renamed from: i */
    public final ArrayList f4830i;

    /* JADX INFO: renamed from: j */
    public final Bundle f4831j;

    /* JADX INFO: renamed from: k */
    public final String f4832k;

    /* JADX INFO: renamed from: l */
    public final ResultReceiver f4833l;

    public GetCredentialRequest(ArrayList arrayList, Bundle bundle, String str, ResultReceiver resultReceiver) {
        arrayList.getClass();
        bundle.getClass();
        resultReceiver.getClass();
        this.f4830i = arrayList;
        this.f4831j = bundle;
        this.f4832k = str;
        this.f4833l = resultReceiver;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5846B(parcel, 1, this.f4830i);
        jt4.m5875w(parcel, 2, this.f4831j);
        jt4.m5878z(parcel, 3, this.f4832k);
        jt4.m5877y(parcel, 4, this.f4833l, i);
        jt4.m5850F(parcel, iM5849E);
    }
}
