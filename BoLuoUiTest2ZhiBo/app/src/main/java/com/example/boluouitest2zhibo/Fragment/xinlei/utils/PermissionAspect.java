package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import android.app.Activity;
import android.content.Context;
import android.util.Log;

import com.example.boluouitest2zhibo.Fragment.xinlei.service.Permission;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.PermissionCheck;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.PermissionCheckService;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.aspectj.lang.NoAspectBoundException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.jetbrains.annotations.NotNull;

//@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001a\u0010\u001a\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\fH\u0002J\b\u0010\u001c\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m104d2 = {"Lcom/seven/movie/commonservice/permission/PermissionAspect;", "", "()V", "permissionCheck", "Lcom/seven/movie/commonservice/permission/PermissionCheckService;", "userPermission", "Lcom/seven/movie/commonservice/permission/Permission;", "aroundJoinPointPermissionCheck", "", "jointPointcut", "Lorg/aspectj/lang/ProceedingJoinPoint;", "checkAnnotationParams", "", AbstractC1022e.f549q, "Ljava/lang/reflect/Method;", "checkMethodParams", "Landroid/app/Activity;", "args", "", "([Ljava/lang/Object;)Landroid/app/Activity;", "checkPermission", "", "context", "Landroid/content/Context;", "permission", "", "executePermissionCheck", "permissionArray", "methodAnnotated", "Companion", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
@Aspect
/* loaded from: classes10.dex */
public final class PermissionAspect {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String POINT_ON_CREATE = "execution(* android.app.Activity.onCreate(..))";
    @NotNull
    public static final String POINT_PERMISSION_CHECK = "execution(@com.seven.movie.commonservice.permission.PermissionCheck * *(..))";
    @NotNull
    public static final String TAG = "PermissionAspect";
    private static /* synthetic */ Throwable ajc$initFailureCause;
    public static /* synthetic */ PermissionAspect ajc$perSingletonInstance = null;
    private PermissionCheckService permissionCheck;
    private Permission userPermission = new Permission();

    static {
        try {
            ajc$postClinit();
        } catch (Throwable th) {
            ajc$initFailureCause = th;
        }
    }

    private static /* synthetic */ void ajc$postClinit() {
        ajc$perSingletonInstance = new PermissionAspect();
    }

    public static PermissionAspect aspectOf() {
        PermissionAspect permissionAspect = ajc$perSingletonInstance;
        if (permissionAspect != null) {
            return permissionAspect;
        }
        throw new NoAspectBoundException("com.seven.movie.commonservice.permission.PermissionAspect", ajc$initFailureCause);
    }

    public static boolean hasAspect() {
        return ajc$perSingletonInstance != null;
    }

    @Pointcut(POINT_PERMISSION_CHECK)
    public final void methodAnnotated() {
    }

    public PermissionAspect() {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.PermissionComponent.PERMISSION_CHECK);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…mponent.PERMISSION_CHECK)");
        this.permissionCheck = (PermissionCheckService) convertServiceForUri;
    }

//    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/commonservice/permission/PermissionAspect$Companion;", "", "()V", "POINT_ON_CREATE", "", "POINT_PERMISSION_CHECK", "TAG", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Around("methodAnnotated()")
    public final void aroundJoinPointPermissionCheck(@NotNull ProceedingJoinPoint jointPointcut) {
        Intrinsics.checkNotNullParameter(jointPointcut, "jointPointcut");
        Signature signature = jointPointcut.getSignature();
        if (signature != null) {
            Method method = ((MethodSignature) signature).getMethod();
            Intrinsics.checkNotNullExpressionValue(method, "methodSignature.method");
            int[] obtainPermission = this.userPermission.obtainPermission(checkAnnotationParams(method));
            Activity checkMethodParams = checkMethodParams(jointPointcut.getArgs());
            if ((!(obtainPermission.length == 0)) && executePermissionCheck(checkMethodParams, obtainPermission)) {
                try {
                    jointPointcut.proceed();
                } catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.aspectj.lang.reflect.MethodSignature");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] checkAnnotationParams(Method method) {
        PermissionCheck permissionCheck;
        return (!method.isAnnotationPresent(PermissionCheck.class) || (permissionCheck = (PermissionCheck) method.getAnnotation(PermissionCheck.class)) == null) ? new int[0] : permissionCheck.value();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity checkMethodParams(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        if (!(!(objArr.length == 0))) {
            return null;
        }
        for (Object obj : objArr) {
            if (obj instanceof Activity) {
                return (Activity) obj;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean executePermissionCheck(Context context, int[] iArr) {
        for (int i : iArr) {
            if (!checkPermission(context, i)) {
                Log.e(TAG, "permission " + i + " is not allowed");
                return false;
            }
        }
        return true;
    }

    private final boolean checkPermission(Context context, int i) {
        return this.permissionCheck.checkPermission(context, i);
    }
}

