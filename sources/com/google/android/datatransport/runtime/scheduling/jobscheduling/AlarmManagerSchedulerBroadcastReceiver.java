package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import java.util.concurrent.Executor;
import p000.RunnableC0457ma;
import p000.c55;
import p000.fg0;
import p000.k89;
import p000.oa1;
import p000.sf0;
import p000.v37;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f4710a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        k89.m6030b(context);
        oa1 oa1VarM3501a = fg0.m3501a();
        oa1VarM3501a.m7903U(queryParameter);
        oa1VarM3501a.f25078l = v37.m10944b(iIntValue);
        if (queryParameter2 != null) {
            oa1VarM3501a.f25077k = Base64.decode(queryParameter2, 0);
        }
        sf0 sf0Var = k89.m6029a().f17432d;
        ((Executor) sf0Var.f32194e).execute(new c55((byte) 3, i, sf0Var, oa1VarM3501a.m7916l(), new RunnableC0457ma((byte) 0)));
    }
}
