package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;
import p000.RunnableC0172ek;
import p000.c55;
import p000.fg0;
import p000.k89;
import p000.oa1;
import p000.sf0;
import p000.v37;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f4711i = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        k89.m6030b(getApplicationContext());
        oa1 oa1VarM3501a = fg0.m3501a();
        oa1VarM3501a.m7903U(string);
        oa1VarM3501a.f25078l = v37.m10944b(i);
        if (string2 != null) {
            oa1VarM3501a.f25077k = Base64.decode(string2, 0);
        }
        sf0 sf0Var = k89.m6029a().f17432d;
        ((Executor) sf0Var.f32194e).execute(new c55((byte) 3, i2, sf0Var, oa1VarM3501a.m7916l(), new RunnableC0172ek((Object) this, (Object) jobParameters, (byte) 20)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
