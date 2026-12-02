package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p30 {

    /* JADX INFO: renamed from: a */
    public static final long f26729a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f26730b = jo7.m5801h(4288059030L);

    /* JADX INFO: renamed from: c */
    public static final float f26731c = 14.0f;

    /* JADX WARN: Failed to calculate best type for var: r30v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r30v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v3 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v3 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v3 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v3 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v5 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v5 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v8 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v8 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to set immutable type for var: r30v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r30v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 k93, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    /* JADX INFO: renamed from: a */
    public static final void m8300a(final String str, final s30 s30Var, final lh6 lh6Var, final w73 w73Var, final y73 y73Var, k93 k93Var, final int i) {
        k93 k93Var2;
        boolean z;
        k93 k93Var3;
        k93 k93Var4 = k93Var;
        str.getClass();
        s30Var.getClass();
        List list = s30Var.f31506a;
        w73Var.getClass();
        y73Var.getClass();
        k93Var4.m6067d0(-122630879);
        int i2 = (k93Var4.m6070f(str) ? 4 : 2) | i | (k93Var4.m6074h(s30Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var4.m6070f(lh6Var) : k93Var4.m6074h(lh6Var) ? 256 : 128;
        }
        int i3 = i2 | (k93Var4.m6074h(w73Var) ? 2048 : 1024) | (k93Var4.m6074h(y73Var) ? 16384 : 8192);
        if (k93Var4.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 26.0f, 0.0f, 0.0f, 13);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, 0);
            int iHashCode = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l = k93Var4.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var4.m6071f0();
            boolean z2 = k93Var4.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var4, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var4, numValueOf);
            tt4.m10369D(k93Var4);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P);
            ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 26.0f, 0.0f, 14.0f, 0.0f, 10);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var4, 48);
            int iHashCode2 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l2 = k93Var4.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, ob5VarM7533T2);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var4, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var4, qh1Var3, k93Var4);
            m8304e(tc5.m10164g(k93Var4, ob5VarM11941P2, qh1Var4, 1.0f, true), k93Var4, 0);
            if (list.size() > 3 || s30Var.f31507b != null) {
                k93Var4.m6065c0(-894997977);
                z = false;
                o99.m7873s(w73Var, null, false, null, null, null, kf2.f17750b, k93Var, ((i3 >> 9) & 14) | 805306368, 510);
                k93 k93Var5 = k93Var;
                k93Var5.m6090p(false);
                k93Var3 = k93Var5;
            } else {
                k93Var4.m6065c0(-894782713);
                k93Var4.m6090p(false);
                z = false;
                k93Var3 = k93Var4;
            }
            k93Var3.m6090p(r0);
            k93Var3.m6065c0(-611093348);
            for (j39 j39Var : xb1.m12033M0(list, 3)) {
                jp8.m5824a(j39Var, null, e72.m2831y(896027131, new d20(j39Var, str, lh6Var, y73Var), k93Var3), k93Var3, j39.f15649n | 384, 2);
            }
            k93Var3.m6090p(z);
            k93Var3.m6090p(true);
            k93Var2 = k93Var3;
        } else {
            k93Var4.m6056W();
            k93Var2 = k93Var4;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: d30
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    p30.m8300a(str, s30Var, lh6Var, w73Var, y73Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b0  */
    /* JADX INFO: renamed from: b */
    public static final void m8301b(String str, String str2, w73 w73Var, m83 m83Var, y73 y73Var, y73 y73Var2, m83 m83Var2, y60 y60Var, l86 l86Var, v78 v78Var, k93 k93Var, int i) {
        l86 l86Var2;
        v78 v78Var2;
        int i2;
        v78 v78Var3;
        l86 l86Var3;
        String str3;
        int i3;
        Object obj;
        int i4;
        int i5;
        boolean z;
        Object obj2;
        Object obj3;
        Object obj4;
        Object next;
        String str4;
        str.getClass();
        str2.getClass();
        w73Var.getClass();
        m83Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        m83Var2.getClass();
        y60Var.getClass();
        k93Var.m6067d0(-825323473);
        int i6 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(str2) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(m83Var) ? 2048 : 1024) | (k93Var.m6074h(y73Var) ? 16384 : 8192) | (k93Var.m6074h(y73Var2) ? 131072 : 65536) | (k93Var.m6074h(m83Var2) ? 1048576 : 524288) | (k93Var.m6074h(y60Var) ? 8388608 : 4194304) | 301989888;
        if (k93Var.m6053T(i6 & 1, (306783379 & i6) != 306783378)) {
            k93Var.m6058Y();
            int i7 = i & 1;
            Object obj5 = ti1.f33974a;
            if (i7 == 0 || k93Var.m6036B()) {
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj5) {
                    objM6051Q = ov6.m8183k(l86.class, qx7VarM1626a, null, null, k93Var);
                }
                l86 l86Var4 = (l86) objM6051Q;
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
                boolean zM6070f2 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q2 == obj5) {
                    objM6051Q2 = ov6.m8183k(v78.class, qx7VarM1626a2, null, null, k93Var);
                }
                i2 = i6 & (-2113929217);
                v78Var3 = (v78) objM6051Q2;
                l86Var3 = l86Var4;
            } else {
                k93Var.m6056W();
                i2 = i6 & (-2113929217);
                l86Var3 = l86Var;
                v78Var3 = v78Var;
            }
            int i8 = i2;
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(y60Var.f41396d, k93Var, 0);
            ef5 ef5VarM12515L = y95.m12515L(l86Var3, k93Var, 8);
            fb4 fb4Var = ((n60) ef5VarM3832u.getValue()).f23308a;
            if (fb4Var == null || !z14.m12812k(fb4Var.f9151b, str)) {
                fb4Var = null;
            }
            int i9 = i8 & 14;
            boolean z2 = i9 == 4;
            Object objM6051Q3 = k93Var.m6051Q();
            if (z2 || objM6051Q3 == obj5) {
                objM6051Q3 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q3);
            }
            ef5 ef5Var = (ef5) objM6051Q3;
            boolean z3 = (i8 & 458752) == 131072;
            Object objM6051Q4 = k93Var.m6051Q();
            if (z3 || objM6051Q4 == obj5) {
                objM6051Q4 = new C0534od(y73Var2, (byte) 2);
                k93Var.m6083l0(objM6051Q4);
            }
            r49 r49VarM2088y = cr4.m2088y((y73) objM6051Q4, k93Var);
            int i10 = 29360128 & i8;
            boolean z4 = (i10 == 8388608 || k93Var.m6074h(y60Var)) | (i9 == 4);
            Object objM6051Q5 = k93Var.m6051Q();
            if (z4 || objM6051Q5 == obj5) {
                objM6051Q5 = new e20(y60Var, str, null, (byte) 1);
                k93Var.m6083l0(objM6051Q5);
            }
            ni0.m7558l(str, y60Var, (m83) objM6051Q5, k93Var);
            if (fb4Var == null || (str4 = fb4Var.f9150a) == null) {
                str3 = str2;
            } else {
                if (nl8.m7654p0(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    str3 = str4;
                } else {
                    str3 = str2;
                }
            }
            s30 s30Var = fb4Var == null ? new s30(null, null, 15) : ((n60) ef5VarM3832u.getValue()).f23310c;
            lh6 lh6Var = (lh6) ef5VarM12515L.getValue();
            boolean z5 = fb4Var == null && ((n60) ef5VarM3832u.getValue()).f23311d;
            boolean z6 = fb4Var == null && !((n60) ef5VarM3832u.getValue()).f23311d;
            boolean z7 = i10 == 8388608 || k93Var.m6074h(y60Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (z7 || objM6051Q6 == obj5) {
                i3 = i9;
                obj = obj5;
                i4 = i10;
                i5 = 8388608;
                z = true;
                obj2 = null;
                Object c0673s3 = new C0673s3(0, y60Var, y60.class, "loadMoreRecentTracks", "loadMoreRecentTracks()V", 0, (byte) 21);
                k93Var.m6083l0(c0673s3);
                objM6051Q6 = c0673s3;
            } else {
                i4 = i10;
                obj = obj5;
                i5 = 8388608;
                z = true;
                obj2 = null;
                i3 = i9;
            }
            w73 w73Var2 = (w73) ((x83) objM6051Q6);
            boolean z8 = (i4 == i5 || k93Var.m6074h(y60Var)) ? z : false;
            Object objM6051Q7 = k93Var.m6051Q();
            Object obj6 = obj;
            if (z8 || objM6051Q7 == obj6) {
                obj3 = obj6;
                objM6051Q7 = new C0673s3(0, y60Var, y60.class, "retryRecentTracks", "retryRecentTracks()V", 0, (byte) 22);
                k93Var.m6083l0(objM6051Q7);
            } else {
                obj3 = obj6;
            }
            w73 w73Var3 = (w73) ((x83) objM6051Q7);
            boolean z9 = (i4 == i5 || k93Var.m6074h(y60Var)) ? z : false;
            Object objM6051Q8 = k93Var.m6051Q();
            Object obj7 = obj3;
            if (z9 || objM6051Q8 == obj7) {
                obj4 = obj7;
                objM6051Q8 = new C0015ae(0, y60Var, y60.class, "retry", "retry()Lkotlin/Unit;", 8, (byte) 1);
                k93Var.m6083l0(objM6051Q8);
            } else {
                obj4 = obj7;
            }
            w73 w73Var4 = (w73) objM6051Q8;
            boolean z10 = ((i4 == i5 || k93Var.m6074h(y60Var)) ? z : false) | (i3 == 4 ? z : false);
            if ((i8 & 7168) != 2048) {
                z = false;
            }
            boolean z11 = z10 | z;
            Object objM6051Q9 = k93Var.m6051Q();
            Object obj8 = obj4;
            if (z11 || objM6051Q9 == obj8) {
                objM6051Q9 = new C0618qn(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x02e5: CONSTRUCTOR (r3v6 'objM6051Q9' java.lang.Object) = (r3v0 ?? I:??[OBJECT, ARRAY]), (r45v0 'str' java.lang.String), (r48v0 'm83Var' m83), (4 byte) A[MD:(java.lang.Object, java.lang.Object, java.lang.Object, byte):void (m)] (LINE:742) call: qn.<init>(java.lang.Object, java.lang.Object, java.lang.Object, byte):void type: CONSTRUCTOR in method: p30.b(java.lang.String, java.lang.String, w73, m83, y73, y73, m83, y60, l86, v78, k93, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1114
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.p30.m8301b(java.lang.String, java.lang.String, w73, m83, y73, y73, m83, y60, l86, v78, k93, int):void");
            }

            /* JADX WARN: Code duplicated, block: B:122:0x01f0  */
            /* JADX WARN: Code duplicated, block: B:125:0x01f8  */
            /* JADX WARN: Code duplicated, block: B:128:0x0207  */
            /* JADX WARN: Code duplicated, block: B:130:0x0219  */
            /* JADX WARN: Code duplicated, block: B:135:0x022d A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:136:0x022f  */
            /* JADX WARN: Code duplicated, block: B:138:0x0232  */
            /* JADX WARN: Code duplicated, block: B:139:0x0243 A[PHI: r7
  0x0243: PHI (r7v8 java.util.List) = (r7v7 java.util.List), (r7v9 java.util.List) binds: [B:134:0x022b, B:138:0x0232] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:140:0x0245  */
            /* JADX WARN: Code duplicated, block: B:142:0x0249  */
            /* JADX WARN: Code duplicated, block: B:146:0x0293  */
            /* JADX WARN: Code duplicated, block: B:151:0x02ad  */
            /* JADX WARN: Code duplicated, block: B:154:0x02c7  */
            /* JADX WARN: Code duplicated, block: B:155:0x02c9  */
            /* JADX WARN: Code duplicated, block: B:159:0x02d2  */
            /* JADX WARN: Code duplicated, block: B:167:0x02e9  */
            /* JADX WARN: Code duplicated, block: B:170:0x031d  */
            /* JADX WARN: Code duplicated, block: B:171:0x031f  */
            /* JADX WARN: Code duplicated, block: B:176:0x032b  */
            /* JADX WARN: Code duplicated, block: B:179:0x0385  */
            /* JADX WARN: Code duplicated, block: B:180:0x038b  */
            /* JADX WARN: Code duplicated, block: B:183:0x03b6  */
            /* JADX WARN: Code duplicated, block: B:187:0x03d0  */
            /* JADX WARN: Code duplicated, block: B:190:0x0401  */
            /* JADX WARN: Code duplicated, block: B:191:0x0403  */
            /* JADX WARN: Code duplicated, block: B:199:0x0417  */
            /* JADX WARN: Code duplicated, block: B:202:0x041e  */
            /* JADX WARN: Code duplicated, block: B:203:0x0420  */
            /* JADX WARN: Code duplicated, block: B:206:0x042f  */
            /* JADX WARN: Code duplicated, block: B:207:0x0431  */
            /* JADX WARN: Code duplicated, block: B:210:0x043b  */
            /* JADX WARN: Code duplicated, block: B:211:0x043d  */
            /* JADX WARN: Code duplicated, block: B:214:0x0445  */
            /* JADX WARN: Code duplicated, block: B:216:0x0449  */
            /* JADX WARN: Code duplicated, block: B:219:0x0452  */
            /* JADX WARN: Code duplicated, block: B:221:0x0456  */
            /* JADX WARN: Code duplicated, block: B:225:0x0461  */
            /* JADX WARN: Code duplicated, block: B:226:0x0463  */
            /* JADX WARN: Code duplicated, block: B:229:0x0471  */
            /* JADX WARN: Code duplicated, block: B:230:0x0473  */
            /* JADX WARN: Code duplicated, block: B:233:0x047c  */
            /* JADX WARN: Code duplicated, block: B:234:0x047e  */
            /* JADX WARN: Code duplicated, block: B:237:0x048d A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:239:0x049c  */
            /* JADX WARN: Code duplicated, block: B:242:0x04e1  */
            /* JADX WARN: Code duplicated, block: B:245:0x04f7 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:246:0x04f9  */
            /* JADX WARN: Code duplicated, block: B:249:0x0592 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:250:0x0594  */
            /* JADX WARN: Code duplicated, block: B:253:0x05ab A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:254:0x05ad  */
            /* JADX WARN: Code duplicated, block: B:257:0x05e4  */
            /* JADX WARN: Code duplicated, block: B:259:0x0606 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:260:0x0608  */
            /* JADX WARN: Code duplicated, block: B:263:0x061c A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:264:0x061e  */
            /* JADX WARN: Code duplicated, block: B:266:0x0631  */
            /* JADX WARN: Code duplicated, block: B:274:0x021c A[SYNTHETIC] */
            /* JADX INFO: renamed from: c */
            public static final void m8302c(final String str, final String str2, final s30 s30Var, final lh6 lh6Var, final boolean z, final boolean z2, w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final m83 m83Var, final y73 y73Var, k93 k93Var, final int i) {
                int i2;
                w73 w73Var5;
                ef5 ef5Var;
                boolean z3;
                boolean zM6070f;
                Object objM6051Q;
                ArrayList arrayList;
                Iterator it;
                Object next;
                int iOrdinal;
                final List list;
                dd3 dd3VarM4473a;
                Object objM6051Q2;
                ef5 ef5Var2;
                boolean zM6070f2;
                Object objM6051Q3;
                boolean z4;
                Object objM6051Q4;
                ef5 ef5Var3;
                final boolean z5;
                boolean z6;
                boolean z7;
                Object objM6051Q5;
                yi4 yi4Var;
                Object objM6051Q6;
                boolean zM6070f3;
                Object objM6051Q7;
                boolean z8;
                boolean z9;
                boolean z10;
                boolean z11;
                boolean z12;
                s30 s30Var2;
                boolean z13;
                boolean z14;
                boolean z15;
                boolean z16;
                boolean zM6070f4;
                Object objM6051Q8;
                final String str3;
                k93 k93Var2;
                k93 k93Var3;
                yi4 yi4Var2;
                Object objM6051Q9;
                boolean zM6070f5;
                Object objM6051Q10;
                boolean zM6070f6;
                Object objM6051Q11;
                ef5 ef5Var4;
                boolean zM6070f7;
                Object objM6051Q12;
                boolean zM6070f8;
                Object objM6051Q13;
                boolean zM6070f9;
                Object objM6051Q14;
                k93 k93Var4 = k93Var;
                str.getClass();
                str2.getClass();
                s30Var.getClass();
                Integer num = s30Var.f31507b;
                List listM12032L0 = s30Var.f31506a;
                w73Var.getClass();
                w73Var2.getClass();
                w73Var3.getClass();
                w73Var4.getClass();
                m83Var.getClass();
                y73Var.getClass();
                k93Var4.m6067d0(-2012168724);
                if ((i & 6) == 0) {
                    i2 = (k93Var4.m6070f(str) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= k93Var4.m6070f(str2) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= (i & 512) == 0 ? k93Var4.m6070f(s30Var) : k93Var4.m6074h(s30Var) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i2 |= (i & 4096) == 0 ? k93Var4.m6070f(lh6Var) : k93Var4.m6074h(lh6Var) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    i2 |= k93Var4.m6072g(z) ? 16384 : 8192;
                }
                if ((i & 196608) == 0) {
                    i2 |= k93Var4.m6072g(z2) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i2 |= k93Var4.m6074h(w73Var) ? 1048576 : 524288;
                }
                if ((i & 12582912) == 0) {
                    i2 |= k93Var4.m6074h(w73Var2) ? 8388608 : 4194304;
                }
                if ((i & 100663296) == 0) {
                    i2 |= k93Var4.m6074h(w73Var3) ? 67108864 : 33554432;
                }
                if ((i & 805306368) == 0) {
                    i2 |= k93Var4.m6074h(w73Var4) ? 536870912 : 268435456;
                }
                int i3 = (k93Var4.m6074h(m83Var) ? (char) 4 : (char) 2) | (k93Var4.m6074h(y73Var) ? ' ' : (char) 16);
                if (k93Var4.m6053T(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 19) == 18) ? false : true)) {
                    yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var4);
                    final kz2 kz2Var = (kz2) k93Var4.m6078j(oj1.f25526i);
                    Object[] objArr = {str};
                    Object objM6051Q15 = k93Var4.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (objM6051Q15 == c0769up) {
                        objM6051Q15 = new C0061bk((byte) 25);
                        k93Var4.m6083l0(objM6051Q15);
                    }
                    ef5 ef5Var5 = (ef5) cp4.m2007N(objArr, (w73) objM6051Q15, k93Var4, 48);
                    Object[] objArr2 = {str};
                    Object objM6051Q16 = k93Var4.m6051Q();
                    if (objM6051Q16 == c0769up) {
                        objM6051Q16 = new C0061bk((byte) 23);
                        k93Var4.m6083l0(objM6051Q16);
                    }
                    ef5 ef5Var6 = (ef5) cp4.m2007N(objArr2, (w73) objM6051Q16, k93Var4, 48);
                    int i4 = i2 & 14;
                    boolean z17 = i4 == 4;
                    Object objM6051Q17 = k93Var4.m6051Q();
                    if (z17 || objM6051Q17 == c0769up) {
                        objM6051Q17 = i15.m4847q(Boolean.FALSE);
                        k93Var4.m6083l0(objM6051Q17);
                    }
                    ef5 ef5Var7 = (ef5) objM6051Q17;
                    String string = nl8.m7639L0((String) ef5Var5.getValue()).toString();
                    if (string.length() > 0) {
                        ef5Var = ef5Var7;
                    } else {
                        ef5Var = ef5Var7;
                        if (((r30) ef5Var6.getValue()) == r30.Newest) {
                            z3 = false;
                        }
                        zM6070f = k93Var4.m6070f(listM12032L0) | k93Var4.m6070f(string) | k93Var4.m6066d(((r30) ef5Var6.getValue()).ordinal());
                        objM6051Q = k93Var4.m6051Q();
                        if (zM6070f || objM6051Q == c0769up) {
                            if (string.length() != 0) {
                                arrayList = new ArrayList();
                                it = listM12032L0.iterator();
                                while (it.hasNext()) {
                                    Iterator it2 = it;
                                    next = it2.next();
                                    if (nl8.m7641c0(((j39) next).f15653c, string, true)) {
                                        arrayList.add(next);
                                    }
                                    it = it2;
                                }
                                listM12032L0 = arrayList;
                            }
                            iOrdinal = ((r30) ef5Var6.getValue()).ordinal();
                            if (iOrdinal == 0) {
                                objM6051Q = listM12032L0;
                            } else if (iOrdinal == 1) {
                                listM12032L0.getClass();
                                objM6051Q = new z05(listM12032L0);
                            } else if (iOrdinal != 2) {
                                fr2.m3615n();
                                return;
                            } else {
                                listM12032L0 = xb1.m12032L0(listM12032L0, new b30(new C0938z9((byte) 18), (byte) 0));
                                objM6051Q = listM12032L0;
                            }
                            k93Var4.m6083l0(objM6051Q);
                        }
                        list = (List) objM6051Q;
                        WeakHashMap weakHashMap = nn9.f24117w;
                        float fM11163d = z14.m12814m(s05.m9513l(k93Var4).f24123f, k93Var4).m11163d() + 18.0f + 46.0f;
                        float fMo1367a = z14.m12814m(new ur2(s05.m9513l(k93Var4).f24122e, s05.m9513l(k93Var4).f24120c), k93Var4).mo1367a();
                        dd3VarM4473a = hd3.m4473a(k93Var4);
                        objM6051Q2 = k93Var4.m6051Q();
                        if (objM6051Q2 == c0769up) {
                            objM6051Q2 = i15.m4847q(null);
                            k93Var4.m6083l0(objM6051Q2);
                        }
                        ef5Var2 = (ef5) objM6051Q2;
                        zM6070f2 = k93Var4.m6070f(dd3VarM4473a);
                        objM6051Q3 = k93Var4.m6051Q();
                        if (zM6070f2 || objM6051Q3 == c0769up) {
                            objM6051Q3 = new nb3(dd3VarM4473a, new C0126da(ef5Var2, (byte) 11));
                            k93Var4.m6083l0(objM6051Q3);
                        }
                        nb3 nb3Var = (nb3) objM6051Q3;
                        if (i4 == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objM6051Q4 = k93Var4.m6051Q();
                        if (z4 || objM6051Q4 == c0769up) {
                            objM6051Q4 = i15.m4847q(Boolean.FALSE);
                            k93Var4.m6083l0(objM6051Q4);
                        }
                        ef5Var3 = (ef5) objM6051Q4;
                        if (num != null || s30Var.f31508c || s30Var.f31509d) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        Object[] objArr3 = {str, Boolean.valueOf(z5), num, Integer.valueOf(list.size()), Boolean.valueOf(z3)};
                        boolean zM6072g = k93Var4.m6072g(z5) | k93Var4.m6070f(ef5Var3) | k93Var4.m6072g(z3) | k93Var4.m6074h(list) | k93Var4.m6070f(yi4VarM322a);
                        if ((29360128 & i2) == 8388608) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = zM6072g | z6;
                        objM6051Q5 = k93Var4.m6051Q();
                        if (!z7 || objM6051Q5 == c0769up) {
                            objM6051Q5 = new m30(z5, z3, w73Var2, ef5Var3, list, yi4VarM322a, (nn1) null);
                            yi4Var = yi4VarM322a;
                            k93Var4.m6083l0(objM6051Q5);
                        } else {
                            yi4Var = yi4VarM322a;
                        }
                        ni0.m7562n(objArr3, (m83) objM6051Q5, k93Var4);
                        lb5 lb5Var = lb5.f19503i;
                        ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                        nk3 nk3Var = e65.f7205r;
                        long j = f26729a;
                        ob5 ob5VarM5463s = j15.m5463s(C0863x8.m11969p(ob5VarM7960d, j, nk3Var));
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode = Long.hashCode(k93Var4.f17470T);
                        n16 n16VarM6082l = k93Var4.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM5463s);
                        ni1.f23866d.getClass();
                        k93Var4.m6071f0();
                        if (k93Var4.f17469S) {
                            k93Var4.m6080k(te4.f33812a0);
                        } else {
                            k93Var4.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var4, s15VarM9036c);
                        tt4.m10372G(fv7.f10074E, k93Var4, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var4, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var4);
                        tt4.m10372G(fv7.f10073D, k93Var4, ob5VarM11941P);
                        ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                        objM6051Q6 = k93Var4.m6051Q();
                        if (objM6051Q6 == c0769up) {
                            objM6051Q6 = new C0864x9(ef5Var2, (byte) 6);
                            k93Var4.m6083l0(objM6051Q6);
                        }
                        ob5 ob5VarM7846Q = o99.m7846Q(ob5VarM7960d2, (y73) objM6051Q6);
                        zM6070f3 = k93Var4.m6070f(yi4Var);
                        objM6051Q7 = k93Var4.m6051Q();
                        if (zM6070f3 || objM6051Q7 == c0769up) {
                            objM6051Q7 = new C0128dc(yi4Var, (byte) 4);
                            k93Var4.m6083l0(objM6051Q7);
                        }
                        ob5 ob5VarM10873E = v15.m10873E(ob5VarM7846Q, dd3VarM4473a, (w73) objM6051Q7);
                        int i5 = w20.f37984d;
                        float f = 54.0f + fMo1367a;
                        float f2 = f26731c;
                        iw5 iw5VarM7566p = ni0.m7566p(0.0f, fM11163d + 26.0f, 0.0f, f + f2 + 24.0f, 5);
                        boolean zM6074h = k93Var4.m6074h(list);
                        if ((i2 & 112) == 32) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z18 = zM6074h | z8;
                        if ((i2 & 7168) != 2048 || ((i2 & 4096) != 0 && k93Var4.m6074h(lh6Var))) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z19 = z18 | z9;
                        if ((i3 & 14) == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean zM6074h2 = z19 | z10 | k93Var4.m6074h(kz2Var);
                        if ((i3 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z20 = zM6074h2 | z11;
                        if ((57344 & i2) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        boolean z21 = z20 | z12;
                        if ((i2 & 896) != 256) {
                            if ((i2 & 512) != 0) {
                                s30Var2 = s30Var;
                                if (k93Var4.m6074h(s30Var2)) {
                                }
                                boolean z22 = z21 | z13;
                                if ((458752 & i2) == 131072) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                boolean zM6072g2 = z22 | z14 | k93Var4.m6072g(z5);
                                if ((1879048192 & i2) == 536870912) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                boolean z23 = zM6072g2 | z15;
                                if ((234881024 & i2) == 67108864) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                zM6070f4 = z23 | z16 | k93Var4.m6070f(string);
                                objM6051Q8 = k93Var4.m6051Q();
                                if (!zM6070f4 || objM6051Q8 == c0769up) {
                                    str3 = string;
                                    final s30 s30Var3 = s30Var2;
                                    k93Var2 = k93Var;
                                    y73 y73Var2 = new y73() { // from class: c30
                                        @Override // p000.y73
                                        /* JADX INFO: renamed from: c */
                                        public final Object mo37c(Object obj) {
                                            mi4 mi4Var = (mi4) obj;
                                            mi4Var.getClass();
                                            C0938z9 c0938z9 = new C0938z9((byte) 19);
                                            List list2 = list;
                                            mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                            boolean z24 = z;
                                            s30 s30Var4 = s30Var3;
                                            boolean z25 = z2;
                                            if (z24 || s30Var4.f31508c || z25 || s30Var4.f31509d || list2.isEmpty()) {
                                                mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z24, s30Var4, list2, z5, z25, w73Var4, w73Var3, str3)));
                                            }
                                            return dc9.f5870a;
                                        }
                                    };
                                    k93Var2.m6083l0(y73Var2);
                                    objM6051Q8 = y73Var2;
                                } else {
                                    k93Var2 = k93Var4;
                                    str3 = string;
                                }
                                k93Var3 = k93Var2;
                                yi4Var2 = yi4Var;
                                zl5.m13026e(ob5VarM10873E, yi4Var2, iw5VarM7566p, null, null, null, false, null, (y73) objM6051Q8, k93Var3, 0, 504);
                                objM6051Q9 = k93Var3.m6051Q();
                                if (objM6051Q9 == c0769up) {
                                    objM6051Q9 = new C0061bk((byte) 24);
                                    k93Var3.m6083l0(objM6051Q9);
                                }
                                w73 w73Var6 = (w73) objM6051Q9;
                                zM6070f5 = k93Var3.m6070f(yi4Var2);
                                objM6051Q10 = k93Var3.m6051Q();
                                if (zM6070f5 || objM6051Q10 == c0769up) {
                                    objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                                    k93Var3.m6083l0(objM6051Q10);
                                }
                                w73 w73Var7 = (w73) objM6051Q10;
                                ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), fM11163d + 56.0f);
                                byte b = nb3.f23497d;
                                v15.m10897h(nb3Var, w73Var6, w73Var7, ob5VarM7964h, 0.0f, j, k93Var3, b | 196656, 16);
                                int i6 = b | ((i2 >> 15) & 112);
                                w73Var5 = w73Var;
                                m8307h(nb3Var, w73Var5, k93Var3, i6);
                                mx0 mx0Var = fv7.f10112q;
                                uz0 uz0Var = uz0.f36301a;
                                qz0.m9034a(C0863x8.m11968o(ob8.m7964h(ob8.m7962f(uz0Var.m10834b(lb5Var, mx0Var), 1.0f), f + 68.0f), new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(j)), null, 0L, 2139095040L, 0), null, 6), k93Var3, 0);
                                String str4 = (String) ef5Var5.getValue();
                                zM6070f6 = k93Var3.m6070f(str3) | k93Var3.m6070f(yi4Var2) | k93Var3.m6070f(ef5Var5);
                                objM6051Q11 = k93Var3.m6051Q();
                                if (zM6070f6 || objM6051Q11 == c0769up) {
                                    objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                                    k93Var3.m6083l0(objM6051Q11);
                                }
                                y73 y73Var3 = (y73) objM6051Q11;
                                ef5Var4 = ef5Var;
                                zM6070f7 = k93Var3.m6070f(ef5Var4);
                                objM6051Q12 = k93Var3.m6051Q();
                                if (zM6070f7 || objM6051Q12 == c0769up) {
                                    objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                                    k93Var3.m6083l0(objM6051Q12);
                                }
                                w20.m11255a(str4, y73Var3, (w73) objM6051Q12, ni0.m7533T(j15.m5470z(uz0Var.m10834b(lb5Var, mx0Var)), 24.0f, 0.0f, 24.0f, f2, 2), k93Var3, 0);
                                k93Var4 = k93Var3;
                                k93Var4.m6090p(true);
                                if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                                    k93Var4.m6065c0(-958667859);
                                    r30 r30Var = (r30) ef5Var6.getValue();
                                    zM6070f8 = k93Var4.m6070f(ef5Var6) | k93Var4.m6070f(yi4Var2) | k93Var4.m6070f(ef5Var4);
                                    objM6051Q13 = k93Var4.m6051Q();
                                    if (zM6070f8 || objM6051Q13 == c0769up) {
                                        objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                                        k93Var4.m6083l0(objM6051Q13);
                                    }
                                    y73 y73Var4 = (y73) objM6051Q13;
                                    zM6070f9 = k93Var4.m6070f(ef5Var4);
                                    objM6051Q14 = k93Var4.m6051Q();
                                    if (zM6070f9 || objM6051Q14 == c0769up) {
                                        objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                                        k93Var4.m6083l0(objM6051Q14);
                                    }
                                    w20.m11258d(r30Var, y73Var4, (w73) objM6051Q14, k93Var4, 0);
                                    k93Var4.m6090p(false);
                                } else {
                                    k93Var4.m6065c0(346252918);
                                    k93Var4.m6090p(false);
                                }
                            } else {
                                s30Var2 = s30Var;
                            }
                            z13 = false;
                            boolean z24 = z21 | z13;
                            if ((458752 & i2) == 131072) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            boolean zM6072g3 = z24 | z14 | k93Var4.m6072g(z5);
                            if ((1879048192 & i2) == 536870912) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            boolean z25 = zM6072g3 | z15;
                            if ((234881024 & i2) == 67108864) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zM6070f4 = z25 | z16 | k93Var4.m6070f(string);
                            objM6051Q8 = k93Var4.m6051Q();
                            if (zM6070f4) {
                                str3 = string;
                                final s30 s30Var4 = s30Var2;
                                k93Var2 = k93Var;
                                y73 y73Var5 = new y73() { // from class: c30
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj) {
                                        mi4 mi4Var = (mi4) obj;
                                        mi4Var.getClass();
                                        C0938z9 c0938z9 = new C0938z9((byte) 19);
                                        List list2 = list;
                                        mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                        boolean z26 = z;
                                        s30 s30Var5 = s30Var4;
                                        boolean z27 = z2;
                                        if (z26 || s30Var5.f31508c || z27 || s30Var5.f31509d || list2.isEmpty()) {
                                            mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z26, s30Var5, list2, z5, z27, w73Var4, w73Var3, str3)));
                                        }
                                        return dc9.f5870a;
                                    }
                                };
                                k93Var2.m6083l0(y73Var5);
                                objM6051Q8 = y73Var5;
                            } else {
                                str3 = string;
                                final s30 s30Var5 = s30Var2;
                                k93Var2 = k93Var;
                                y73 y73Var6 = new y73() { // from class: c30
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj) {
                                        mi4 mi4Var = (mi4) obj;
                                        mi4Var.getClass();
                                        C0938z9 c0938z9 = new C0938z9((byte) 19);
                                        List list2 = list;
                                        mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                        boolean z26 = z;
                                        s30 s30Var6 = s30Var5;
                                        boolean z27 = z2;
                                        if (z26 || s30Var6.f31508c || z27 || s30Var6.f31509d || list2.isEmpty()) {
                                            mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z26, s30Var6, list2, z5, z27, w73Var4, w73Var3, str3)));
                                        }
                                        return dc9.f5870a;
                                    }
                                };
                                k93Var2.m6083l0(y73Var6);
                                objM6051Q8 = y73Var6;
                            }
                            k93Var3 = k93Var2;
                            yi4Var2 = yi4Var;
                            zl5.m13026e(ob5VarM10873E, yi4Var2, iw5VarM7566p, null, null, null, false, null, (y73) objM6051Q8, k93Var3, 0, 504);
                            objM6051Q9 = k93Var3.m6051Q();
                            if (objM6051Q9 == c0769up) {
                                objM6051Q9 = new C0061bk((byte) 24);
                                k93Var3.m6083l0(objM6051Q9);
                            }
                            w73 w73Var8 = (w73) objM6051Q9;
                            zM6070f5 = k93Var3.m6070f(yi4Var2);
                            objM6051Q10 = k93Var3.m6051Q();
                            if (zM6070f5) {
                                objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                                k93Var3.m6083l0(objM6051Q10);
                            } else {
                                objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                                k93Var3.m6083l0(objM6051Q10);
                            }
                            w73 w73Var9 = (w73) objM6051Q10;
                            ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), fM11163d + 56.0f);
                            byte b2 = nb3.f23497d;
                            v15.m10897h(nb3Var, w73Var8, w73Var9, ob5VarM7964h2, 0.0f, j, k93Var3, b2 | 196656, 16);
                            int i7 = b2 | ((i2 >> 15) & 112);
                            w73Var5 = w73Var;
                            m8307h(nb3Var, w73Var5, k93Var3, i7);
                            mx0 mx0Var2 = fv7.f10112q;
                            uz0 uz0Var2 = uz0.f36301a;
                            qz0.m9034a(C0863x8.m11968o(ob8.m7964h(ob8.m7962f(uz0Var2.m10834b(lb5Var, mx0Var2), 1.0f), f + 68.0f), new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(j)), null, 0L, 2139095040L, 0), null, 6), k93Var3, 0);
                            String str5 = (String) ef5Var5.getValue();
                            zM6070f6 = k93Var3.m6070f(str3) | k93Var3.m6070f(yi4Var2) | k93Var3.m6070f(ef5Var5);
                            objM6051Q11 = k93Var3.m6051Q();
                            if (zM6070f6) {
                                objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                                k93Var3.m6083l0(objM6051Q11);
                            } else {
                                objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                                k93Var3.m6083l0(objM6051Q11);
                            }
                            y73 y73Var7 = (y73) objM6051Q11;
                            ef5Var4 = ef5Var;
                            zM6070f7 = k93Var3.m6070f(ef5Var4);
                            objM6051Q12 = k93Var3.m6051Q();
                            if (zM6070f7) {
                                objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                                k93Var3.m6083l0(objM6051Q12);
                            } else {
                                objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                                k93Var3.m6083l0(objM6051Q12);
                            }
                            w20.m11255a(str5, y73Var7, (w73) objM6051Q12, ni0.m7533T(j15.m5470z(uz0Var2.m10834b(lb5Var, mx0Var2)), 24.0f, 0.0f, 24.0f, f2, 2), k93Var3, 0);
                            k93Var4 = k93Var3;
                            k93Var4.m6090p(true);
                            if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                                k93Var4.m6065c0(-958667859);
                                r30 r30Var2 = (r30) ef5Var6.getValue();
                                zM6070f8 = k93Var4.m6070f(ef5Var6) | k93Var4.m6070f(yi4Var2) | k93Var4.m6070f(ef5Var4);
                                objM6051Q13 = k93Var4.m6051Q();
                                if (zM6070f8) {
                                    objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                                    k93Var4.m6083l0(objM6051Q13);
                                } else {
                                    objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                                    k93Var4.m6083l0(objM6051Q13);
                                }
                                y73 y73Var8 = (y73) objM6051Q13;
                                zM6070f9 = k93Var4.m6070f(ef5Var4);
                                objM6051Q14 = k93Var4.m6051Q();
                                if (zM6070f9) {
                                    objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                                    k93Var4.m6083l0(objM6051Q14);
                                } else {
                                    objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                                    k93Var4.m6083l0(objM6051Q14);
                                }
                                w20.m11258d(r30Var2, y73Var8, (w73) objM6051Q14, k93Var4, 0);
                                k93Var4.m6090p(false);
                            } else {
                                k93Var4.m6065c0(346252918);
                                k93Var4.m6090p(false);
                            }
                        } else {
                            s30Var2 = s30Var;
                        }
                        z13 = true;
                        boolean z26 = z21 | z13;
                        if ((458752 & i2) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        boolean zM6072g4 = z26 | z14 | k93Var4.m6072g(z5);
                        if ((1879048192 & i2) == 536870912) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        boolean z27 = zM6072g4 | z15;
                        if ((234881024 & i2) == 67108864) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zM6070f4 = z27 | z16 | k93Var4.m6070f(string);
                        objM6051Q8 = k93Var4.m6051Q();
                        if (zM6070f4) {
                            str3 = string;
                            final s30 s30Var6 = s30Var2;
                            k93Var2 = k93Var;
                            y73 y73Var9 = new y73() { // from class: c30
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj) {
                                    mi4 mi4Var = (mi4) obj;
                                    mi4Var.getClass();
                                    C0938z9 c0938z9 = new C0938z9((byte) 19);
                                    List list2 = list;
                                    mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                    boolean z28 = z;
                                    s30 s30Var7 = s30Var6;
                                    boolean z29 = z2;
                                    if (z28 || s30Var7.f31508c || z29 || s30Var7.f31509d || list2.isEmpty()) {
                                        mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z28, s30Var7, list2, z5, z29, w73Var4, w73Var3, str3)));
                                    }
                                    return dc9.f5870a;
                                }
                            };
                            k93Var2.m6083l0(y73Var9);
                            objM6051Q8 = y73Var9;
                        } else {
                            str3 = string;
                            final s30 s30Var7 = s30Var2;
                            k93Var2 = k93Var;
                            y73 y73Var10 = new y73() { // from class: c30
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj) {
                                    mi4 mi4Var = (mi4) obj;
                                    mi4Var.getClass();
                                    C0938z9 c0938z9 = new C0938z9((byte) 19);
                                    List list2 = list;
                                    mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                    boolean z28 = z;
                                    s30 s30Var8 = s30Var7;
                                    boolean z29 = z2;
                                    if (z28 || s30Var8.f31508c || z29 || s30Var8.f31509d || list2.isEmpty()) {
                                        mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z28, s30Var8, list2, z5, z29, w73Var4, w73Var3, str3)));
                                    }
                                    return dc9.f5870a;
                                }
                            };
                            k93Var2.m6083l0(y73Var10);
                            objM6051Q8 = y73Var10;
                        }
                        k93Var3 = k93Var2;
                        yi4Var2 = yi4Var;
                        zl5.m13026e(ob5VarM10873E, yi4Var2, iw5VarM7566p, null, null, null, false, null, (y73) objM6051Q8, k93Var3, 0, 504);
                        objM6051Q9 = k93Var3.m6051Q();
                        if (objM6051Q9 == c0769up) {
                            objM6051Q9 = new C0061bk((byte) 24);
                            k93Var3.m6083l0(objM6051Q9);
                        }
                        w73 w73Var10 = (w73) objM6051Q9;
                        zM6070f5 = k93Var3.m6070f(yi4Var2);
                        objM6051Q10 = k93Var3.m6051Q();
                        if (zM6070f5) {
                            objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                            k93Var3.m6083l0(objM6051Q10);
                        } else {
                            objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                            k93Var3.m6083l0(objM6051Q10);
                        }
                        w73 w73Var11 = (w73) objM6051Q10;
                        ob5 ob5VarM7964h3 = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), fM11163d + 56.0f);
                        byte b3 = nb3.f23497d;
                        v15.m10897h(nb3Var, w73Var10, w73Var11, ob5VarM7964h3, 0.0f, j, k93Var3, b3 | 196656, 16);
                        int i8 = b3 | ((i2 >> 15) & 112);
                        w73Var5 = w73Var;
                        m8307h(nb3Var, w73Var5, k93Var3, i8);
                        mx0 mx0Var3 = fv7.f10112q;
                        uz0 uz0Var3 = uz0.f36301a;
                        qz0.m9034a(C0863x8.m11968o(ob8.m7964h(ob8.m7962f(uz0Var3.m10834b(lb5Var, mx0Var3), 1.0f), f + 68.0f), new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(j)), null, 0L, 2139095040L, 0), null, 6), k93Var3, 0);
                        String str6 = (String) ef5Var5.getValue();
                        zM6070f6 = k93Var3.m6070f(str3) | k93Var3.m6070f(yi4Var2) | k93Var3.m6070f(ef5Var5);
                        objM6051Q11 = k93Var3.m6051Q();
                        if (zM6070f6) {
                            objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                            k93Var3.m6083l0(objM6051Q11);
                        } else {
                            objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                            k93Var3.m6083l0(objM6051Q11);
                        }
                        y73 y73Var11 = (y73) objM6051Q11;
                        ef5Var4 = ef5Var;
                        zM6070f7 = k93Var3.m6070f(ef5Var4);
                        objM6051Q12 = k93Var3.m6051Q();
                        if (zM6070f7) {
                            objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                            k93Var3.m6083l0(objM6051Q12);
                        } else {
                            objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                            k93Var3.m6083l0(objM6051Q12);
                        }
                        w20.m11255a(str6, y73Var11, (w73) objM6051Q12, ni0.m7533T(j15.m5470z(uz0Var3.m10834b(lb5Var, mx0Var3)), 24.0f, 0.0f, 24.0f, f2, 2), k93Var3, 0);
                        k93Var4 = k93Var3;
                        k93Var4.m6090p(true);
                        if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                            k93Var4.m6065c0(-958667859);
                            r30 r30Var3 = (r30) ef5Var6.getValue();
                            zM6070f8 = k93Var4.m6070f(ef5Var6) | k93Var4.m6070f(yi4Var2) | k93Var4.m6070f(ef5Var4);
                            objM6051Q13 = k93Var4.m6051Q();
                            if (zM6070f8) {
                                objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                                k93Var4.m6083l0(objM6051Q13);
                            } else {
                                objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                                k93Var4.m6083l0(objM6051Q13);
                            }
                            y73 y73Var12 = (y73) objM6051Q13;
                            zM6070f9 = k93Var4.m6070f(ef5Var4);
                            objM6051Q14 = k93Var4.m6051Q();
                            if (zM6070f9) {
                                objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                                k93Var4.m6083l0(objM6051Q14);
                            } else {
                                objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                                k93Var4.m6083l0(objM6051Q14);
                            }
                            w20.m11258d(r30Var3, y73Var12, (w73) objM6051Q14, k93Var4, 0);
                            k93Var4.m6090p(false);
                        } else {
                            k93Var4.m6065c0(346252918);
                            k93Var4.m6090p(false);
                        }
                    }
                    z3 = true;
                    zM6070f = k93Var4.m6070f(listM12032L0) | k93Var4.m6070f(string) | k93Var4.m6066d(((r30) ef5Var6.getValue()).ordinal());
                    objM6051Q = k93Var4.m6051Q();
                    if (zM6070f) {
                        if (string.length() != 0) {
                            arrayList = new ArrayList();
                            it = listM12032L0.iterator();
                            while (it.hasNext()) {
                                Iterator it3 = it;
                                next = it3.next();
                                if (nl8.m7641c0(((j39) next).f15653c, string, true)) {
                                    arrayList.add(next);
                                }
                                it = it3;
                            }
                            listM12032L0 = arrayList;
                        }
                        iOrdinal = ((r30) ef5Var6.getValue()).ordinal();
                        if (iOrdinal == 0) {
                            objM6051Q = listM12032L0;
                        } else if (iOrdinal == 1) {
                            listM12032L0.getClass();
                            objM6051Q = new z05(listM12032L0);
                        } else if (iOrdinal != 2) {
                            fr2.m3615n();
                            return;
                        } else {
                            listM12032L0 = xb1.m12032L0(listM12032L0, new b30(new C0938z9((byte) 18), (byte) 0));
                            objM6051Q = listM12032L0;
                        }
                        k93Var4.m6083l0(objM6051Q);
                    } else {
                        if (string.length() != 0) {
                            arrayList = new ArrayList();
                            it = listM12032L0.iterator();
                            while (it.hasNext()) {
                                Iterator it4 = it;
                                next = it4.next();
                                if (nl8.m7641c0(((j39) next).f15653c, string, true)) {
                                    arrayList.add(next);
                                }
                                it = it4;
                            }
                            listM12032L0 = arrayList;
                        }
                        iOrdinal = ((r30) ef5Var6.getValue()).ordinal();
                        if (iOrdinal == 0) {
                            objM6051Q = listM12032L0;
                        } else if (iOrdinal == 1) {
                            listM12032L0.getClass();
                            objM6051Q = new z05(listM12032L0);
                        } else if (iOrdinal != 2) {
                            fr2.m3615n();
                            return;
                        } else {
                            listM12032L0 = xb1.m12032L0(listM12032L0, new b30(new C0938z9((byte) 18), (byte) 0));
                            objM6051Q = listM12032L0;
                        }
                        k93Var4.m6083l0(objM6051Q);
                    }
                    list = (List) objM6051Q;
                    WeakHashMap weakHashMap2 = nn9.f24117w;
                    float fM11163d2 = z14.m12814m(s05.m9513l(k93Var4).f24123f, k93Var4).m11163d() + 18.0f + 46.0f;
                    float fMo1367a2 = z14.m12814m(new ur2(s05.m9513l(k93Var4).f24122e, s05.m9513l(k93Var4).f24120c), k93Var4).mo1367a();
                    dd3VarM4473a = hd3.m4473a(k93Var4);
                    objM6051Q2 = k93Var4.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = i15.m4847q(null);
                        k93Var4.m6083l0(objM6051Q2);
                    }
                    ef5Var2 = (ef5) objM6051Q2;
                    zM6070f2 = k93Var4.m6070f(dd3VarM4473a);
                    objM6051Q3 = k93Var4.m6051Q();
                    if (zM6070f2) {
                        objM6051Q3 = new nb3(dd3VarM4473a, new C0126da(ef5Var2, (byte) 11));
                        k93Var4.m6083l0(objM6051Q3);
                    } else {
                        objM6051Q3 = new nb3(dd3VarM4473a, new C0126da(ef5Var2, (byte) 11));
                        k93Var4.m6083l0(objM6051Q3);
                    }
                    nb3 nb3Var2 = (nb3) objM6051Q3;
                    if (i4 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objM6051Q4 = k93Var4.m6051Q();
                    if (z4) {
                        objM6051Q4 = i15.m4847q(Boolean.FALSE);
                        k93Var4.m6083l0(objM6051Q4);
                    } else {
                        objM6051Q4 = i15.m4847q(Boolean.FALSE);
                        k93Var4.m6083l0(objM6051Q4);
                    }
                    ef5Var3 = (ef5) objM6051Q4;
                    if (num != null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    Object[] objArr4 = {str, Boolean.valueOf(z5), num, Integer.valueOf(list.size()), Boolean.valueOf(z3)};
                    boolean zM6072g5 = k93Var4.m6072g(z5) | k93Var4.m6070f(ef5Var3) | k93Var4.m6072g(z3) | k93Var4.m6074h(list) | k93Var4.m6070f(yi4VarM322a);
                    if ((29360128 & i2) == 8388608) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zM6072g5 | z6;
                    objM6051Q5 = k93Var4.m6051Q();
                    if (z7) {
                        objM6051Q5 = new m30(z5, z3, w73Var2, ef5Var3, list, yi4VarM322a, (nn1) null);
                        yi4Var = yi4VarM322a;
                        k93Var4.m6083l0(objM6051Q5);
                    } else {
                        objM6051Q5 = new m30(z5, z3, w73Var2, ef5Var3, list, yi4VarM322a, (nn1) null);
                        yi4Var = yi4VarM322a;
                        k93Var4.m6083l0(objM6051Q5);
                    }
                    ni0.m7562n(objArr4, (m83) objM6051Q5, k93Var4);
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7960d3 = ob8.m7960d(lb5Var2, 1.0f);
                    nk3 nk3Var2 = e65.f7205r;
                    long j2 = f26729a;
                    ob5 ob5VarM5463s2 = j15.m5463s(C0863x8.m11969p(ob5VarM7960d3, j2, nk3Var2));
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode2 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l2 = k93Var4.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, ob5VarM5463s2);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(te4.f33812a0);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var4, s15VarM9036c2);
                    tt4.m10372G(fv7.f10074E, k93Var4, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var4, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var4);
                    tt4.m10372G(fv7.f10073D, k93Var4, ob5VarM11941P2);
                    ob5 ob5VarM7960d4 = ob8.m7960d(lb5Var2, 1.0f);
                    objM6051Q6 = k93Var4.m6051Q();
                    if (objM6051Q6 == c0769up) {
                        objM6051Q6 = new C0864x9(ef5Var2, (byte) 6);
                        k93Var4.m6083l0(objM6051Q6);
                    }
                    ob5 ob5VarM7846Q2 = o99.m7846Q(ob5VarM7960d4, (y73) objM6051Q6);
                    zM6070f3 = k93Var4.m6070f(yi4Var);
                    objM6051Q7 = k93Var4.m6051Q();
                    if (zM6070f3) {
                        objM6051Q7 = new C0128dc(yi4Var, (byte) 4);
                        k93Var4.m6083l0(objM6051Q7);
                    } else {
                        objM6051Q7 = new C0128dc(yi4Var, (byte) 4);
                        k93Var4.m6083l0(objM6051Q7);
                    }
                    ob5 ob5VarM10873E2 = v15.m10873E(ob5VarM7846Q2, dd3VarM4473a, (w73) objM6051Q7);
                    int i9 = w20.f37984d;
                    float f3 = 54.0f + fMo1367a2;
                    float f4 = f26731c;
                    iw5 iw5VarM7566p2 = ni0.m7566p(0.0f, fM11163d2 + 26.0f, 0.0f, f3 + f4 + 24.0f, 5);
                    boolean zM6074h3 = k93Var4.m6074h(list);
                    if ((i2 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z110 = zM6074h3 | z8;
                    if ((i2 & 7168) != 2048) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    boolean z111 = z110 | z9;
                    if ((i3 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zM6074h4 = z111 | z10 | k93Var4.m6074h(kz2Var);
                    if ((i3 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z28 = zM6074h4 | z11;
                    if ((57344 & i2) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean z29 = z28 | z12;
                    if ((i2 & 896) != 256) {
                        if ((i2 & 512) != 0) {
                            s30Var2 = s30Var;
                            if (k93Var4.m6074h(s30Var2)) {
                            }
                            boolean z210 = z29 | z13;
                            if ((458752 & i2) == 131072) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            boolean zM6072g6 = z210 | z14 | k93Var4.m6072g(z5);
                            if ((1879048192 & i2) == 536870912) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            boolean z211 = zM6072g6 | z15;
                            if ((234881024 & i2) == 67108864) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zM6070f4 = z211 | z16 | k93Var4.m6070f(string);
                            objM6051Q8 = k93Var4.m6051Q();
                            if (zM6070f4) {
                                str3 = string;
                                final s30 s30Var8 = s30Var2;
                                k93Var2 = k93Var;
                                y73 y73Var13 = new y73() { // from class: c30
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj) {
                                        mi4 mi4Var = (mi4) obj;
                                        mi4Var.getClass();
                                        C0938z9 c0938z9 = new C0938z9((byte) 19);
                                        List list2 = list;
                                        mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                        boolean z212 = z;
                                        s30 s30Var9 = s30Var8;
                                        boolean z213 = z2;
                                        if (z212 || s30Var9.f31508c || z213 || s30Var9.f31509d || list2.isEmpty()) {
                                            mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z212, s30Var9, list2, z5, z213, w73Var4, w73Var3, str3)));
                                        }
                                        return dc9.f5870a;
                                    }
                                };
                                k93Var2.m6083l0(y73Var13);
                                objM6051Q8 = y73Var13;
                            } else {
                                str3 = string;
                                final s30 s30Var9 = s30Var2;
                                k93Var2 = k93Var;
                                y73 y73Var14 = new y73() { // from class: c30
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj) {
                                        mi4 mi4Var = (mi4) obj;
                                        mi4Var.getClass();
                                        C0938z9 c0938z9 = new C0938z9((byte) 19);
                                        List list2 = list;
                                        mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                        boolean z212 = z;
                                        s30 s30Var10 = s30Var9;
                                        boolean z213 = z2;
                                        if (z212 || s30Var10.f31508c || z213 || s30Var10.f31509d || list2.isEmpty()) {
                                            mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z212, s30Var10, list2, z5, z213, w73Var4, w73Var3, str3)));
                                        }
                                        return dc9.f5870a;
                                    }
                                };
                                k93Var2.m6083l0(y73Var14);
                                objM6051Q8 = y73Var14;
                            }
                            k93Var3 = k93Var2;
                            yi4Var2 = yi4Var;
                            zl5.m13026e(ob5VarM10873E2, yi4Var2, iw5VarM7566p2, null, null, null, false, null, (y73) objM6051Q8, k93Var3, 0, 504);
                            objM6051Q9 = k93Var3.m6051Q();
                            if (objM6051Q9 == c0769up) {
                                objM6051Q9 = new C0061bk((byte) 24);
                                k93Var3.m6083l0(objM6051Q9);
                            }
                            w73 w73Var12 = (w73) objM6051Q9;
                            zM6070f5 = k93Var3.m6070f(yi4Var2);
                            objM6051Q10 = k93Var3.m6051Q();
                            if (zM6070f5) {
                                objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                                k93Var3.m6083l0(objM6051Q10);
                            } else {
                                objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                                k93Var3.m6083l0(objM6051Q10);
                            }
                            w73 w73Var13 = (w73) objM6051Q10;
                            ob5 ob5VarM7964h4 = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), fM11163d2 + 56.0f);
                            byte b4 = nb3.f23497d;
                            v15.m10897h(nb3Var2, w73Var12, w73Var13, ob5VarM7964h4, 0.0f, j2, k93Var3, b4 | 196656, 16);
                            int i10 = b4 | ((i2 >> 15) & 112);
                            w73Var5 = w73Var;
                            m8307h(nb3Var2, w73Var5, k93Var3, i10);
                            mx0 mx0Var4 = fv7.f10112q;
                            uz0 uz0Var4 = uz0.f36301a;
                            qz0.m9034a(C0863x8.m11968o(ob8.m7964h(ob8.m7962f(uz0Var4.m10834b(lb5Var2, mx0Var4), 1.0f), f3 + 68.0f), new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(j2)), null, 0L, 2139095040L, 0), null, 6), k93Var3, 0);
                            String str7 = (String) ef5Var5.getValue();
                            zM6070f6 = k93Var3.m6070f(str3) | k93Var3.m6070f(yi4Var2) | k93Var3.m6070f(ef5Var5);
                            objM6051Q11 = k93Var3.m6051Q();
                            if (zM6070f6) {
                                objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                                k93Var3.m6083l0(objM6051Q11);
                            } else {
                                objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                                k93Var3.m6083l0(objM6051Q11);
                            }
                            y73 y73Var15 = (y73) objM6051Q11;
                            ef5Var4 = ef5Var;
                            zM6070f7 = k93Var3.m6070f(ef5Var4);
                            objM6051Q12 = k93Var3.m6051Q();
                            if (zM6070f7) {
                                objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                                k93Var3.m6083l0(objM6051Q12);
                            } else {
                                objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                                k93Var3.m6083l0(objM6051Q12);
                            }
                            w20.m11255a(str7, y73Var15, (w73) objM6051Q12, ni0.m7533T(j15.m5470z(uz0Var4.m10834b(lb5Var2, mx0Var4)), 24.0f, 0.0f, 24.0f, f4, 2), k93Var3, 0);
                            k93Var4 = k93Var3;
                            k93Var4.m6090p(true);
                            if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                                k93Var4.m6065c0(-958667859);
                                r30 r30Var4 = (r30) ef5Var6.getValue();
                                zM6070f8 = k93Var4.m6070f(ef5Var6) | k93Var4.m6070f(yi4Var2) | k93Var4.m6070f(ef5Var4);
                                objM6051Q13 = k93Var4.m6051Q();
                                if (zM6070f8) {
                                    objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                                    k93Var4.m6083l0(objM6051Q13);
                                } else {
                                    objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                                    k93Var4.m6083l0(objM6051Q13);
                                }
                                y73 y73Var16 = (y73) objM6051Q13;
                                zM6070f9 = k93Var4.m6070f(ef5Var4);
                                objM6051Q14 = k93Var4.m6051Q();
                                if (zM6070f9) {
                                    objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                                    k93Var4.m6083l0(objM6051Q14);
                                } else {
                                    objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                                    k93Var4.m6083l0(objM6051Q14);
                                }
                                w20.m11258d(r30Var4, y73Var16, (w73) objM6051Q14, k93Var4, 0);
                                k93Var4.m6090p(false);
                            } else {
                                k93Var4.m6065c0(346252918);
                                k93Var4.m6090p(false);
                            }
                        } else {
                            s30Var2 = s30Var;
                        }
                        z13 = false;
                        boolean z212 = z29 | z13;
                        if ((458752 & i2) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        boolean zM6072g7 = z212 | z14 | k93Var4.m6072g(z5);
                        if ((1879048192 & i2) == 536870912) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        boolean z213 = zM6072g7 | z15;
                        if ((234881024 & i2) == 67108864) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zM6070f4 = z213 | z16 | k93Var4.m6070f(string);
                        objM6051Q8 = k93Var4.m6051Q();
                        if (zM6070f4) {
                            str3 = string;
                            final s30 s30Var10 = s30Var2;
                            k93Var2 = k93Var;
                            y73 y73Var17 = new y73() { // from class: c30
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj) {
                                    mi4 mi4Var = (mi4) obj;
                                    mi4Var.getClass();
                                    C0938z9 c0938z9 = new C0938z9((byte) 19);
                                    List list2 = list;
                                    mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                    boolean z214 = z;
                                    s30 s30Var11 = s30Var10;
                                    boolean z215 = z2;
                                    if (z214 || s30Var11.f31508c || z215 || s30Var11.f31509d || list2.isEmpty()) {
                                        mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z214, s30Var11, list2, z5, z215, w73Var4, w73Var3, str3)));
                                    }
                                    return dc9.f5870a;
                                }
                            };
                            k93Var2.m6083l0(y73Var17);
                            objM6051Q8 = y73Var17;
                        } else {
                            str3 = string;
                            final s30 s30Var11 = s30Var2;
                            k93Var2 = k93Var;
                            y73 y73Var18 = new y73() { // from class: c30
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj) {
                                    mi4 mi4Var = (mi4) obj;
                                    mi4Var.getClass();
                                    C0938z9 c0938z9 = new C0938z9((byte) 19);
                                    List list2 = list;
                                    mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                    boolean z214 = z;
                                    s30 s30Var12 = s30Var11;
                                    boolean z215 = z2;
                                    if (z214 || s30Var12.f31508c || z215 || s30Var12.f31509d || list2.isEmpty()) {
                                        mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z214, s30Var12, list2, z5, z215, w73Var4, w73Var3, str3)));
                                    }
                                    return dc9.f5870a;
                                }
                            };
                            k93Var2.m6083l0(y73Var18);
                            objM6051Q8 = y73Var18;
                        }
                        k93Var3 = k93Var2;
                        yi4Var2 = yi4Var;
                        zl5.m13026e(ob5VarM10873E2, yi4Var2, iw5VarM7566p2, null, null, null, false, null, (y73) objM6051Q8, k93Var3, 0, 504);
                        objM6051Q9 = k93Var3.m6051Q();
                        if (objM6051Q9 == c0769up) {
                            objM6051Q9 = new C0061bk((byte) 24);
                            k93Var3.m6083l0(objM6051Q9);
                        }
                        w73 w73Var14 = (w73) objM6051Q9;
                        zM6070f5 = k93Var3.m6070f(yi4Var2);
                        objM6051Q10 = k93Var3.m6051Q();
                        if (zM6070f5) {
                            objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                            k93Var3.m6083l0(objM6051Q10);
                        } else {
                            objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                            k93Var3.m6083l0(objM6051Q10);
                        }
                        w73 w73Var15 = (w73) objM6051Q10;
                        ob5 ob5VarM7964h5 = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), fM11163d2 + 56.0f);
                        byte b5 = nb3.f23497d;
                        v15.m10897h(nb3Var2, w73Var14, w73Var15, ob5VarM7964h5, 0.0f, j2, k93Var3, b5 | 196656, 16);
                        int i11 = b5 | ((i2 >> 15) & 112);
                        w73Var5 = w73Var;
                        m8307h(nb3Var2, w73Var5, k93Var3, i11);
                        mx0 mx0Var5 = fv7.f10112q;
                        uz0 uz0Var5 = uz0.f36301a;
                        qz0.m9034a(C0863x8.m11968o(ob8.m7964h(ob8.m7962f(uz0Var5.m10834b(lb5Var2, mx0Var5), 1.0f), f3 + 68.0f), new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(j2)), null, 0L, 2139095040L, 0), null, 6), k93Var3, 0);
                        String str8 = (String) ef5Var5.getValue();
                        zM6070f6 = k93Var3.m6070f(str3) | k93Var3.m6070f(yi4Var2) | k93Var3.m6070f(ef5Var5);
                        objM6051Q11 = k93Var3.m6051Q();
                        if (zM6070f6) {
                            objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                            k93Var3.m6083l0(objM6051Q11);
                        } else {
                            objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                            k93Var3.m6083l0(objM6051Q11);
                        }
                        y73 y73Var19 = (y73) objM6051Q11;
                        ef5Var4 = ef5Var;
                        zM6070f7 = k93Var3.m6070f(ef5Var4);
                        objM6051Q12 = k93Var3.m6051Q();
                        if (zM6070f7) {
                            objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                            k93Var3.m6083l0(objM6051Q12);
                        } else {
                            objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                            k93Var3.m6083l0(objM6051Q12);
                        }
                        w20.m11255a(str8, y73Var19, (w73) objM6051Q12, ni0.m7533T(j15.m5470z(uz0Var5.m10834b(lb5Var2, mx0Var5)), 24.0f, 0.0f, 24.0f, f4, 2), k93Var3, 0);
                        k93Var4 = k93Var3;
                        k93Var4.m6090p(true);
                        if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                            k93Var4.m6065c0(-958667859);
                            r30 r30Var5 = (r30) ef5Var6.getValue();
                            zM6070f8 = k93Var4.m6070f(ef5Var6) | k93Var4.m6070f(yi4Var2) | k93Var4.m6070f(ef5Var4);
                            objM6051Q13 = k93Var4.m6051Q();
                            if (zM6070f8) {
                                objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                                k93Var4.m6083l0(objM6051Q13);
                            } else {
                                objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                                k93Var4.m6083l0(objM6051Q13);
                            }
                            y73 y73Var110 = (y73) objM6051Q13;
                            zM6070f9 = k93Var4.m6070f(ef5Var4);
                            objM6051Q14 = k93Var4.m6051Q();
                            if (zM6070f9) {
                                objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                                k93Var4.m6083l0(objM6051Q14);
                            } else {
                                objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                                k93Var4.m6083l0(objM6051Q14);
                            }
                            w20.m11258d(r30Var5, y73Var110, (w73) objM6051Q14, k93Var4, 0);
                            k93Var4.m6090p(false);
                        } else {
                            k93Var4.m6065c0(346252918);
                            k93Var4.m6090p(false);
                        }
                    } else {
                        s30Var2 = s30Var;
                    }
                    z13 = true;
                    boolean z214 = z29 | z13;
                    if ((458752 & i2) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean zM6072g8 = z214 | z14 | k93Var4.m6072g(z5);
                    if ((1879048192 & i2) == 536870912) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    boolean z215 = zM6072g8 | z15;
                    if ((234881024 & i2) == 67108864) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zM6070f4 = z215 | z16 | k93Var4.m6070f(string);
                    objM6051Q8 = k93Var4.m6051Q();
                    if (zM6070f4) {
                        str3 = string;
                        final s30 s30Var12 = s30Var2;
                        k93Var2 = k93Var;
                        y73 y73Var111 = new y73() { // from class: c30
                            @Override // p000.y73
                            /* JADX INFO: renamed from: c */
                            public final Object mo37c(Object obj) {
                                mi4 mi4Var = (mi4) obj;
                                mi4Var.getClass();
                                C0938z9 c0938z9 = new C0938z9((byte) 19);
                                List list2 = list;
                                mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                boolean z216 = z;
                                s30 s30Var13 = s30Var12;
                                boolean z217 = z2;
                                if (z216 || s30Var13.f31508c || z217 || s30Var13.f31509d || list2.isEmpty()) {
                                    mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z216, s30Var13, list2, z5, z217, w73Var4, w73Var3, str3)));
                                }
                                return dc9.f5870a;
                            }
                        };
                        k93Var2.m6083l0(y73Var111);
                        objM6051Q8 = y73Var111;
                    } else {
                        str3 = string;
                        final s30 s30Var13 = s30Var2;
                        k93Var2 = k93Var;
                        y73 y73Var112 = new y73() { // from class: c30
                            @Override // p000.y73
                            /* JADX INFO: renamed from: c */
                            public final Object mo37c(Object obj) {
                                mi4 mi4Var = (mi4) obj;
                                mi4Var.getClass();
                                C0938z9 c0938z9 = new C0938z9((byte) 19);
                                List list2 = list;
                                mi4Var.m7191T(list2.size(), new C0236ga(c0938z9, list2, (byte) 8), new C0791va(list2, (byte) 4), new bh1(2039820996, true, new C0424le(list2, str2, lh6Var, m83Var, list2, kz2Var, y73Var)));
                                boolean z216 = z;
                                s30 s30Var14 = s30Var13;
                                boolean z217 = z2;
                                if (z216 || s30Var14.f31508c || z217 || s30Var14.f31509d || list2.isEmpty()) {
                                    mi4Var.m7190R("recent_tracks_status", "status", new bh1(1339420450, true, new e30(z216, s30Var14, list2, z5, z217, w73Var4, w73Var3, str3)));
                                }
                                return dc9.f5870a;
                            }
                        };
                        k93Var2.m6083l0(y73Var112);
                        objM6051Q8 = y73Var112;
                    }
                    k93Var3 = k93Var2;
                    yi4Var2 = yi4Var;
                    zl5.m13026e(ob5VarM10873E2, yi4Var2, iw5VarM7566p2, null, null, null, false, null, (y73) objM6051Q8, k93Var3, 0, 504);
                    objM6051Q9 = k93Var3.m6051Q();
                    if (objM6051Q9 == c0769up) {
                        objM6051Q9 = new C0061bk((byte) 24);
                        k93Var3.m6083l0(objM6051Q9);
                    }
                    w73 w73Var16 = (w73) objM6051Q9;
                    zM6070f5 = k93Var3.m6070f(yi4Var2);
                    objM6051Q10 = k93Var3.m6051Q();
                    if (zM6070f5) {
                        objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                        k93Var3.m6083l0(objM6051Q10);
                    } else {
                        objM6051Q10 = new C0128dc(yi4Var2, (byte) 5);
                        k93Var3.m6083l0(objM6051Q10);
                    }
                    w73 w73Var17 = (w73) objM6051Q10;
                    ob5 ob5VarM7964h6 = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), fM11163d2 + 56.0f);
                    byte b6 = nb3.f23497d;
                    v15.m10897h(nb3Var2, w73Var16, w73Var17, ob5VarM7964h6, 0.0f, j2, k93Var3, b6 | 196656, 16);
                    int i12 = b6 | ((i2 >> 15) & 112);
                    w73Var5 = w73Var;
                    m8307h(nb3Var2, w73Var5, k93Var3, i12);
                    mx0 mx0Var6 = fv7.f10112q;
                    uz0 uz0Var6 = uz0.f36301a;
                    qz0.m9034a(C0863x8.m11968o(ob8.m7964h(ob8.m7962f(uz0Var6.m10834b(lb5Var2, mx0Var6), 1.0f), f3 + 68.0f), new oo4(zl5.m13005E(new bc1(bc1.f2454h), new bc1(j2)), null, 0L, 2139095040L, 0), null, 6), k93Var3, 0);
                    String str9 = (String) ef5Var5.getValue();
                    zM6070f6 = k93Var3.m6070f(str3) | k93Var3.m6070f(yi4Var2) | k93Var3.m6070f(ef5Var5);
                    objM6051Q11 = k93Var3.m6051Q();
                    if (zM6070f6) {
                        objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                        k93Var3.m6083l0(objM6051Q11);
                    } else {
                        objM6051Q11 = new C0643ra(str3, yi4Var2, ef5Var5, (byte) 3);
                        k93Var3.m6083l0(objM6051Q11);
                    }
                    y73 y73Var113 = (y73) objM6051Q11;
                    ef5Var4 = ef5Var;
                    zM6070f7 = k93Var3.m6070f(ef5Var4);
                    objM6051Q12 = k93Var3.m6051Q();
                    if (zM6070f7) {
                        objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                        k93Var3.m6083l0(objM6051Q12);
                    } else {
                        objM6051Q12 = new C0126da(ef5Var4, (byte) 13);
                        k93Var3.m6083l0(objM6051Q12);
                    }
                    w20.m11255a(str9, y73Var113, (w73) objM6051Q12, ni0.m7533T(j15.m5470z(uz0Var6.m10834b(lb5Var2, mx0Var6)), 24.0f, 0.0f, 24.0f, f4, 2), k93Var3, 0);
                    k93Var4 = k93Var3;
                    k93Var4.m6090p(true);
                    if (((Boolean) ef5Var4.getValue()).booleanValue()) {
                        k93Var4.m6065c0(-958667859);
                        r30 r30Var6 = (r30) ef5Var6.getValue();
                        zM6070f8 = k93Var4.m6070f(ef5Var6) | k93Var4.m6070f(yi4Var2) | k93Var4.m6070f(ef5Var4);
                        objM6051Q13 = k93Var4.m6051Q();
                        if (zM6070f8) {
                            objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                            k93Var4.m6083l0(objM6051Q13);
                        } else {
                            objM6051Q13 = new k30(yi4Var2, ef5Var6, ef5Var4);
                            k93Var4.m6083l0(objM6051Q13);
                        }
                        y73 y73Var114 = (y73) objM6051Q13;
                        zM6070f9 = k93Var4.m6070f(ef5Var4);
                        objM6051Q14 = k93Var4.m6051Q();
                        if (zM6070f9) {
                            objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                            k93Var4.m6083l0(objM6051Q14);
                        } else {
                            objM6051Q14 = new C0126da(ef5Var4, (byte) 14);
                            k93Var4.m6083l0(objM6051Q14);
                        }
                        w20.m11258d(r30Var6, y73Var114, (w73) objM6051Q14, k93Var4, 0);
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(346252918);
                        k93Var4.m6090p(false);
                    }
                } else {
                    w73Var5 = w73Var;
                    k93Var4.m6056W();
                }
                hj7 hj7VarM6095u = k93Var4.m6095u();
                if (hj7VarM6095u != null) {
                    final w73 w73Var18 = w73Var5;
                    hj7VarM6095u.f12920d = new m83() { // from class: a30
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i | 1);
                            p30.m8302c(str, str2, s30Var, lh6Var, z, z2, w73Var18, w73Var2, w73Var3, w73Var4, m83Var, y73Var, (k93) obj, iM4828F);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX INFO: renamed from: d */
            public static final void m8303d(String str, q03 q03Var, long j, p13 p13Var, ob5 ob5Var, k93 k93Var, int i) {
                ob5 ob5Var2;
                ob5 ob5VarM6765r;
                k93Var.m6067d0(-1634635428);
                int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(q03Var) ? 32 : 16) | 24576;
                if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
                    int i3 = i2 & 14;
                    boolean z = i3 == 4;
                    Object objM6051Q = k93Var.m6051Q();
                    Object obj = ti1.f33974a;
                    if (z || objM6051Q == obj) {
                        objM6051Q = i15.m4847q(Boolean.FALSE);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ef5 ef5Var = (ef5) objM6051Q;
                    boolean zBooleanValue = ((Boolean) ef5Var.getValue()).booleanValue();
                    lb5 lb5Var = lb5.f19503i;
                    if (zBooleanValue) {
                        k93Var.m6065c0(1073395679);
                        Object objM6051Q2 = k93Var.m6051Q();
                        if (objM6051Q2 == obj) {
                            objM6051Q2 = new C0099cm((byte) 21);
                            k93Var.m6083l0(objM6051Q2);
                        }
                        ob5 ob5VarM12788B = z14.m12788B(lb5Var, (y73) objM6051Q2);
                        Object objM6051Q3 = k93Var.m6051Q();
                        if (objM6051Q3 == obj) {
                            objM6051Q3 = new C0099cm((byte) 22);
                            k93Var.m6083l0(objM6051Q3);
                        }
                        ob5VarM6765r = ld0.m6765r(ob5VarM12788B, (y73) objM6051Q3);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1073405892);
                        k93Var.m6090p(false);
                        ob5VarM6765r = lb5Var;
                    }
                    long j2 = bc1.f2451e;
                    long jM8959o = qu4.m8959o(18);
                    boolean zM6070f = k93Var.m6070f(ef5Var);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (zM6070f || objM6051Q4 == obj) {
                        objM6051Q4 = new C0864x9(ef5Var, (byte) 8);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    pw8.m8565b(str, ob5VarM6765r, j2, j, null, p13Var, q03Var, 0L, null, null, jM8959o, 1, false, 1, 0, (y73) objM6051Q4, null, k93Var, i3 | 1597824 | ((i2 << 18) & 29360128), 28080, 165672);
                    ob5Var2 = lb5Var;
                } else {
                    k93Var.m6056W();
                    ob5Var2 = ob5Var;
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new h30(str, q03Var, j, p13Var, ob5Var2, i);
                }
            }

            /* JADX INFO: renamed from: e */
            public static final void m8304e(if4 if4Var, k93 k93Var, int i) {
                k93Var.m6067d0(1371917233);
                int i2 = i | (k93Var.m6070f(if4Var) ? 4 : 2);
                if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
                    String strM5641b = jd4.m5641b(mc4.f21846q7, new Object[0]);
                    Object objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0099cm((byte) 20);
                        k93Var.m6083l0(objM6051Q);
                    }
                    pw8.m8565b(strM5641b, e38.m2744b(if4Var, false, (y73) objM6051Q), bc1.f2451e, qu4.m8959o(20), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0928z(if4Var, i, (byte) 7);
                }
            }

            /* JADX INFO: renamed from: f */
            public static final void m8305f(int i, w73 w73Var, w73 w73Var2, k93 k93Var, j39 j39Var, String str, boolean z) {
                j39 j39Var2;
                dc4 dc4Var;
                qh1 qh1Var;
                lb5 lb5Var;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(-1581118114);
                int i2 = i | ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2) | (k93Var2.m6070f(str) ? 32 : 16) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var2.m6074h(w73Var) ? 2048 : 1024) | (k93Var2.m6074h(w73Var2) ? 16384 : 8192);
                if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 20.0f, 0.0f, 4.0f, 0.0f, 10);
                    lx0 lx0Var = fv7.f10115t;
                    C0853wz c0853wz = r00.f29640a;
                    cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    boolean z2 = k93Var2.f17469S;
                    dc4 dc4Var2 = te4.f33812a0;
                    if (z2) {
                        k93Var2.m6080k(dc4Var2);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var2 = fv7.f10075F;
                    tt4.m10372G(qh1Var2, k93Var2, cu7VarM628a);
                    qh1 qh1Var3 = fv7.f10074E;
                    tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var4 = fv7.f10076G;
                    tt4.m10372G(qh1Var4, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var5 = fv7.f10073D;
                    tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P);
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    ob5 ob5VarM2498q = ds7.m2498q(ob8.m7966j(new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 62.0f, 0.0f, 2), false, null, new tr7(0), w73Var, 11);
                    cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM2498q);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var2);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var2, k93Var2, cu7VarM628a2);
                    tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var4, k93Var2);
                    tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P2);
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 42.0f), ot7.m8136b(6.0f)), jo7.m5801h(4280887593L), e65.f7205r);
                    int i3 = 0;
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var2);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var2, k93Var2, s15VarM9036c);
                    tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var2, qh1Var4, k93Var2);
                    tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P3);
                    pr3 pr3VarM3834w = fy5.m3834w();
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 22.0f);
                    long j = f26730b;
                    lq3.m6935a(pr3VarM3834w, null, ob5VarM7970n, j, k93Var, 3504, 0);
                    k93 k93Var3 = k93Var;
                    if (nl8.m7654p0(j39Var.f15655e)) {
                        dc4Var = dc4Var2;
                        qh1Var = qh1Var3;
                        lb5Var = lb5Var2;
                        k93Var3.m6065c0(493386770);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(493257996);
                        dc4Var = dc4Var2;
                        qh1Var = qh1Var3;
                        lb5Var = lb5Var2;
                        l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                        k93Var3 = k93Var;
                        i3 = 0;
                        k93Var3.m6090p(false);
                    }
                    lb5 lb5Var3 = lb5Var;
                    tt4.m10380f((i2 >> 6) & 14, k93Var3, uz0.f36301a.mo10593a(lb5Var3), z);
                    k93Var3.m6090p(true);
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    ob5 ob5VarM7533T2 = ni0.m7533T(new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 15.0f, 0.0f, 40.0f, 0.0f, 10);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, i3);
                    int iHashCode4 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l4 = k93Var3.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM7533T2);
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var2, k93Var3, xc1VarM11457a);
                    tt4.m10372G(qh1Var, k93Var3, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var3, qh1Var4, k93Var3);
                    tt4.m10372G(qh1Var5, k93Var3, ob5VarM11941P4);
                    m8303d(j39Var.f15653c, cp4.m1997D(k93Var3), qu4.m8959o(14), p13.f26602n, null, k93Var3, 3456);
                    String str2 = j39Var.f15654d;
                    if (nl8.m7654p0(str2)) {
                        str2 = str;
                    }
                    pw8.m8565b(str2, null, j, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(16), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(true);
                    j39Var2 = j39Var;
                    z14.m12806d(w73Var2, ob8.m7970n(lb5Var3, 48.0f), false, null, null, e72.m2831y(-1719884388, new C0385kc(j39Var2, (byte) 1), k93Var2), k93Var2, ((i2 >> 12) & 14) | 1572912, 60);
                    k93Var2.m6090p(true);
                } else {
                    j39Var2 = j39Var;
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0904yc(j39Var2, str, z, w73Var, w73Var2, i);
                }
            }

            /* JADX INFO: renamed from: g */
            public static final void m8306g(int i, int i2, w73 w73Var, k93 k93Var, String str) {
                w73 w73Var2;
                int i3;
                w73 w73Var3;
                w73 w73Var4;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(744463109);
                int i4 = i | (k93Var.m6070f(str) ? 4 : 2);
                int i5 = i2 & 2;
                if (i5 != 0) {
                    i3 = i4 | 48;
                    w73Var2 = w73Var;
                } else {
                    w73Var2 = w73Var;
                    i3 = i4 | (k93Var2.m6074h(w73Var2) ? 32 : 16);
                }
                int i6 = i3;
                if (k93Var2.m6053T(i6 & 1, (i6 & 19) != 18)) {
                    w73 w73Var5 = i5 != 0 ? null : w73Var2;
                    ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7962f(lb5.f19503i, 1.0f), 26.0f, 8.0f);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    pw8.m8565b(str, tc5.m10164g(k93Var2, ob5VarM11941P, fv7.f10073D, 1.0f, true), f26730b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i6 & 14) | 24960, 0, 261992);
                    k93Var2 = k93Var;
                    if (w73Var5 != null) {
                        k93Var2.m6065c0(569349219);
                        w73Var4 = w73Var5;
                        o99.m7873s(w73Var4, null, false, null, null, null, kf2.f17753e, k93Var2, ((i6 >> 3) & 14) | 805306368, 510);
                        k93Var2.m6090p(false);
                    } else {
                        w73Var4 = w73Var5;
                        k93Var2.m6065c0(470104601);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(true);
                    w73Var3 = w73Var4;
                } else {
                    k93Var2.m6056W();
                    w73Var3 = w73Var2;
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new g30(str, w73Var3, i, i2, (byte) 0);
                }
            }

            /* JADX INFO: renamed from: h */
            public static final void m8307h(nb3 nb3Var, w73 w73Var, k93 k93Var, int i) {
                int i2;
                nb3 nb3Var2 = nb3Var;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(308948744);
                if ((i & 6) == 0) {
                    i2 = ((i & 8) == 0 ? k93Var2.m6070f(nb3Var2) : k93Var2.m6074h(nb3Var2) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
                }
                if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7964h = ob8.m7964h(ni0.m7533T(ni0.m7531R(j15.m5440H(qp4.m8847f(ob8.m7962f(lb5Var, 1.0f))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13), 46.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7964h);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    int i3 = i2;
                    mt7 mt7Var = ot7.f26218a;
                    mx0 mx0Var = fv7.f10108m;
                    uz0 uz0Var = uz0.f36301a;
                    ob5 ob5VarM7970n = ob8.m7970n(uz0Var.m10834b(lb5Var, mx0Var), 46.0f);
                    bh1 bh1VarM2831y = e72.m2831y(-942871928, new C0756uc(w73Var, (byte) 3), k93Var2);
                    int i4 = nb3.f23497d | 196608 | (i3 & 14);
                    e72.m2809c(nb3Var2, mt7Var, ob5VarM7970n, null, 0L, bh1VarM2831y, k93Var2, i4, 24);
                    nb3Var2 = nb3Var;
                    k93Var2 = k93Var;
                    e72.m2809c(nb3Var2, mt7Var, ob8.m7964h(ob8.m7975s(uz0Var.m10834b(lb5Var, fv7.f10109n), 0.0f, 160.0f, 1), 46.0f), null, 0L, kf2.f17752d, k93Var2, i4, 24);
                    k93Var2.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0773ut(nb3Var2, w73Var, i, (byte) 1);
                }
            }
        }
