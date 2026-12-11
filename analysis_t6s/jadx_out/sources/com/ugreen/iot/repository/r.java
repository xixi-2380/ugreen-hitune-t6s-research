package com.ugreen.iot.repository;

import com.ugreen.care.domain.model.file.FileUploadBiz;
import com.ugreen.data.HttpResult;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(ContinuationImpl continuationImpl) {
        UserRepository$updatePwdSendMobileCode$1 userRepository$updatePwdSendMobileCode$1;
        if (continuationImpl instanceof UserRepository$updatePwdSendMobileCode$1) {
            userRepository$updatePwdSendMobileCode$1 = (UserRepository$updatePwdSendMobileCode$1) continuationImpl;
            int i3 = userRepository$updatePwdSendMobileCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$updatePwdSendMobileCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$updatePwdSendMobileCode$1 = new UserRepository$updatePwdSendMobileCode$1(this, continuationImpl);
            }
        } else {
            userRepository$updatePwdSendMobileCode$1 = new UserRepository$updatePwdSendMobileCode$1(this, continuationImpl);
        }
        Object objE0 = userRepository$updatePwdSendMobileCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$updatePwdSendMobileCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objE0);
            userRepository$updatePwdSendMobileCode$1.label = 1;
            objE0 = com.ugreen.net.b.e0(userRepository$updatePwdSendMobileCode$1);
            if (objE0 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objE0);
        }
        HttpResult httpResult = (HttpResult) objE0;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(Map map, ContinuationImpl continuationImpl) {
        UserRepository$updateUserInfo$1 userRepository$updateUserInfo$1;
        if (continuationImpl instanceof UserRepository$updateUserInfo$1) {
            userRepository$updateUserInfo$1 = (UserRepository$updateUserInfo$1) continuationImpl;
            int i3 = userRepository$updateUserInfo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$updateUserInfo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$updateUserInfo$1 = new UserRepository$updateUserInfo$1(this, continuationImpl);
            }
        } else {
            userRepository$updateUserInfo$1 = new UserRepository$updateUserInfo$1(this, continuationImpl);
        }
        Object objF0 = userRepository$updateUserInfo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$updateUserInfo$1.label;
        if (i10 == 0) {
            kotlin.f.b(objF0);
            userRepository$updateUserInfo$1.label = 1;
            objF0 = com.ugreen.net.b.f29384a.f0(map, userRepository$updateUserInfo$1);
            if (objF0 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objF0);
        }
        HttpResult httpResult = (HttpResult) objF0;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(String str, ContinuationImpl continuationImpl) {
        UserRepository$uploadAvatar$1 userRepository$uploadAvatar$1;
        if (continuationImpl instanceof UserRepository$uploadAvatar$1) {
            userRepository$uploadAvatar$1 = (UserRepository$uploadAvatar$1) continuationImpl;
            int i3 = userRepository$uploadAvatar$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$uploadAvatar$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$uploadAvatar$1 = new UserRepository$uploadAvatar$1(this, continuationImpl);
            }
        } else {
            userRepository$uploadAvatar$1 = new UserRepository$uploadAvatar$1(this, continuationImpl);
        }
        Object obj = userRepository$uploadAvatar$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$uploadAvatar$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        com.ugreen.care.repo.file.a aVar = new com.ugreen.care.repo.file.a();
        FileUploadBiz fileUploadBiz = FileUploadBiz.AppAvatar;
        userRepository$uploadAvatar$1.label = 1;
        Object objE = aVar.e(str, fileUploadBiz, userRepository$uploadAvatar$1);
        return objE == coroutineSingletons ? coroutineSingletons : objE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(Map map, ContinuationImpl continuationImpl) {
        UserRepository$versionCheckUpgrade$1 userRepository$versionCheckUpgrade$1;
        if (continuationImpl instanceof UserRepository$versionCheckUpgrade$1) {
            userRepository$versionCheckUpgrade$1 = (UserRepository$versionCheckUpgrade$1) continuationImpl;
            int i3 = userRepository$versionCheckUpgrade$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$versionCheckUpgrade$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$versionCheckUpgrade$1 = new UserRepository$versionCheckUpgrade$1(this, continuationImpl);
            }
        } else {
            userRepository$versionCheckUpgrade$1 = new UserRepository$versionCheckUpgrade$1(this, continuationImpl);
        }
        Object objK0 = userRepository$versionCheckUpgrade$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$versionCheckUpgrade$1.label;
        if (i10 == 0) {
            kotlin.f.b(objK0);
            userRepository$versionCheckUpgrade$1.label = 1;
            objK0 = com.ugreen.net.b.k0(map, userRepository$versionCheckUpgrade$1);
            if (objK0 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objK0);
        }
        HttpResult httpResult = (HttpResult) objK0;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        UserRepository$contentDetail$1 userRepository$contentDetail$1;
        if (continuationImpl instanceof UserRepository$contentDetail$1) {
            userRepository$contentDetail$1 = (UserRepository$contentDetail$1) continuationImpl;
            int i3 = userRepository$contentDetail$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$contentDetail$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$contentDetail$1 = new UserRepository$contentDetail$1(this, continuationImpl);
            }
        } else {
            userRepository$contentDetail$1 = new UserRepository$contentDetail$1(this, continuationImpl);
        }
        Object objR = userRepository$contentDetail$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$contentDetail$1.label;
        if (i10 == 0) {
            kotlin.f.b(objR);
            userRepository$contentDetail$1.label = 1;
            objR = com.ugreen.net.b.r(str, userRepository$contentDetail$1);
            if (objR == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objR);
        }
        HttpResult httpResult = (HttpResult) objR;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Map map, ContinuationImpl continuationImpl) {
        UserRepository$destoryUser$1 userRepository$destoryUser$1;
        if (continuationImpl instanceof UserRepository$destoryUser$1) {
            userRepository$destoryUser$1 = (UserRepository$destoryUser$1) continuationImpl;
            int i3 = userRepository$destoryUser$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$destoryUser$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$destoryUser$1 = new UserRepository$destoryUser$1(this, continuationImpl);
            }
        } else {
            userRepository$destoryUser$1 = new UserRepository$destoryUser$1(this, continuationImpl);
        }
        Object objI = userRepository$destoryUser$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$destoryUser$1.label;
        if (i10 == 0) {
            kotlin.f.b(objI);
            userRepository$destoryUser$1.label = 1;
            objI = com.ugreen.net.b.f29384a.i(map, userRepository$destoryUser$1);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objI);
        }
        HttpResult httpResult = (HttpResult) objI;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        UserRepository$destoryUserSendCode$1 userRepository$destoryUserSendCode$1;
        if (continuationImpl instanceof UserRepository$destoryUserSendCode$1) {
            userRepository$destoryUserSendCode$1 = (UserRepository$destoryUserSendCode$1) continuationImpl;
            int i3 = userRepository$destoryUserSendCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$destoryUserSendCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$destoryUserSendCode$1 = new UserRepository$destoryUserSendCode$1(this, continuationImpl);
            }
        } else {
            userRepository$destoryUserSendCode$1 = new UserRepository$destoryUserSendCode$1(this, continuationImpl);
        }
        Object objJ = userRepository$destoryUserSendCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$destoryUserSendCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objJ);
            userRepository$destoryUserSendCode$1.label = 1;
            objJ = com.ugreen.net.b.j(userRepository$destoryUserSendCode$1);
            if (objJ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objJ);
        }
        HttpResult httpResult = (HttpResult) objJ;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Map map, ContinuationImpl continuationImpl) {
        UserRepository$emailCodeLogin$1 userRepository$emailCodeLogin$1;
        if (continuationImpl instanceof UserRepository$emailCodeLogin$1) {
            userRepository$emailCodeLogin$1 = (UserRepository$emailCodeLogin$1) continuationImpl;
            int i3 = userRepository$emailCodeLogin$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$emailCodeLogin$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$emailCodeLogin$1 = new UserRepository$emailCodeLogin$1(this, continuationImpl);
            }
        } else {
            userRepository$emailCodeLogin$1 = new UserRepository$emailCodeLogin$1(this, continuationImpl);
        }
        Object objK = userRepository$emailCodeLogin$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$emailCodeLogin$1.label;
        if (i10 == 0) {
            kotlin.f.b(objK);
            userRepository$emailCodeLogin$1.label = 1;
            objK = com.ugreen.net.b.f29384a.k(map, userRepository$emailCodeLogin$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objK);
        }
        HttpResult httpResult = (HttpResult) objK;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Map map, ContinuationImpl continuationImpl) {
        UserRepository$emailCodeLoginSendMailCode$1 userRepository$emailCodeLoginSendMailCode$1;
        if (continuationImpl instanceof UserRepository$emailCodeLoginSendMailCode$1) {
            userRepository$emailCodeLoginSendMailCode$1 = (UserRepository$emailCodeLoginSendMailCode$1) continuationImpl;
            int i3 = userRepository$emailCodeLoginSendMailCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$emailCodeLoginSendMailCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$emailCodeLoginSendMailCode$1 = new UserRepository$emailCodeLoginSendMailCode$1(this, continuationImpl);
            }
        } else {
            userRepository$emailCodeLoginSendMailCode$1 = new UserRepository$emailCodeLoginSendMailCode$1(this, continuationImpl);
        }
        Object objL = userRepository$emailCodeLoginSendMailCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$emailCodeLoginSendMailCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objL);
            userRepository$emailCodeLoginSendMailCode$1.label = 1;
            objL = com.ugreen.net.b.f29384a.l(map, userRepository$emailCodeLoginSendMailCode$1);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objL);
        }
        HttpResult httpResult = (HttpResult) objL;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Map map, ContinuationImpl continuationImpl) {
        UserRepository$emailPasswordLogin$1 userRepository$emailPasswordLogin$1;
        if (continuationImpl instanceof UserRepository$emailPasswordLogin$1) {
            userRepository$emailPasswordLogin$1 = (UserRepository$emailPasswordLogin$1) continuationImpl;
            int i3 = userRepository$emailPasswordLogin$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$emailPasswordLogin$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$emailPasswordLogin$1 = new UserRepository$emailPasswordLogin$1(this, continuationImpl);
            }
        } else {
            userRepository$emailPasswordLogin$1 = new UserRepository$emailPasswordLogin$1(this, continuationImpl);
        }
        Object objM = userRepository$emailPasswordLogin$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$emailPasswordLogin$1.label;
        if (i10 == 0) {
            kotlin.f.b(objM);
            userRepository$emailPasswordLogin$1.label = 1;
            objM = com.ugreen.net.b.f29384a.m(map, userRepository$emailPasswordLogin$1);
            if (objM == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objM);
        }
        HttpResult httpResult = (HttpResult) objM;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(Map map, ContinuationImpl continuationImpl) {
        UserRepository$emailRegister$1 userRepository$emailRegister$1;
        if (continuationImpl instanceof UserRepository$emailRegister$1) {
            userRepository$emailRegister$1 = (UserRepository$emailRegister$1) continuationImpl;
            int i3 = userRepository$emailRegister$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$emailRegister$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$emailRegister$1 = new UserRepository$emailRegister$1(this, continuationImpl);
            }
        } else {
            userRepository$emailRegister$1 = new UserRepository$emailRegister$1(this, continuationImpl);
        }
        Object objN = userRepository$emailRegister$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$emailRegister$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            userRepository$emailRegister$1.label = 1;
            objN = com.ugreen.net.b.f29384a.n(map, userRepository$emailRegister$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objN);
        }
        HttpResult httpResult = (HttpResult) objN;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(ContinuationImpl continuationImpl) {
        UserRepository$envInfo$1 userRepository$envInfo$1;
        if (continuationImpl instanceof UserRepository$envInfo$1) {
            userRepository$envInfo$1 = (UserRepository$envInfo$1) continuationImpl;
            int i3 = userRepository$envInfo$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$envInfo$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$envInfo$1 = new UserRepository$envInfo$1(this, continuationImpl);
            }
        } else {
            userRepository$envInfo$1 = new UserRepository$envInfo$1(this, continuationImpl);
        }
        Object objT = userRepository$envInfo$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$envInfo$1.label;
        if (i10 == 0) {
            kotlin.f.b(objT);
            userRepository$envInfo$1.label = 1;
            objT = com.ugreen.net.b.t(userRepository$envInfo$1);
            if (objT == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objT);
        }
        HttpResult httpResult = (HttpResult) objT;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Map map, ContinuationImpl continuationImpl) {
        UserRepository$findPwdSendMailCode$1 userRepository$findPwdSendMailCode$1;
        if (continuationImpl instanceof UserRepository$findPwdSendMailCode$1) {
            userRepository$findPwdSendMailCode$1 = (UserRepository$findPwdSendMailCode$1) continuationImpl;
            int i3 = userRepository$findPwdSendMailCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$findPwdSendMailCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$findPwdSendMailCode$1 = new UserRepository$findPwdSendMailCode$1(this, continuationImpl);
            }
        } else {
            userRepository$findPwdSendMailCode$1 = new UserRepository$findPwdSendMailCode$1(this, continuationImpl);
        }
        Object objO = userRepository$findPwdSendMailCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$findPwdSendMailCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objO);
            userRepository$findPwdSendMailCode$1.label = 1;
            objO = com.ugreen.net.b.f29384a.o(map, userRepository$findPwdSendMailCode$1);
            if (objO == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objO);
        }
        HttpResult httpResult = (HttpResult) objO;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Map map, ContinuationImpl continuationImpl) {
        UserRepository$findPwdSendMobileCode$1 userRepository$findPwdSendMobileCode$1;
        if (continuationImpl instanceof UserRepository$findPwdSendMobileCode$1) {
            userRepository$findPwdSendMobileCode$1 = (UserRepository$findPwdSendMobileCode$1) continuationImpl;
            int i3 = userRepository$findPwdSendMobileCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$findPwdSendMobileCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$findPwdSendMobileCode$1 = new UserRepository$findPwdSendMobileCode$1(this, continuationImpl);
            }
        } else {
            userRepository$findPwdSendMobileCode$1 = new UserRepository$findPwdSendMobileCode$1(this, continuationImpl);
        }
        Object objP = userRepository$findPwdSendMobileCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$findPwdSendMobileCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objP);
            userRepository$findPwdSendMobileCode$1.label = 1;
            objP = com.ugreen.net.b.f29384a.p(map, userRepository$findPwdSendMobileCode$1);
            if (objP == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objP);
        }
        HttpResult httpResult = (HttpResult) objP;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(ContinuationImpl continuationImpl) {
        UserRepository$getCountryList$1 userRepository$getCountryList$1;
        if (continuationImpl instanceof UserRepository$getCountryList$1) {
            userRepository$getCountryList$1 = (UserRepository$getCountryList$1) continuationImpl;
            int i3 = userRepository$getCountryList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$getCountryList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$getCountryList$1 = new UserRepository$getCountryList$1(this, continuationImpl);
            }
        } else {
            userRepository$getCountryList$1 = new UserRepository$getCountryList$1(this, continuationImpl);
        }
        Object objS = userRepository$getCountryList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$getCountryList$1.label;
        if (i10 == 0) {
            kotlin.f.b(objS);
            userRepository$getCountryList$1.label = 1;
            objS = com.ugreen.net.b.s(userRepository$getCountryList$1);
            if (objS == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objS);
        }
        HttpResult httpResult = (HttpResult) objS;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(Map map, ContinuationImpl continuationImpl) {
        UserRepository$loginSendMobileCode$1 userRepository$loginSendMobileCode$1;
        if (continuationImpl instanceof UserRepository$loginSendMobileCode$1) {
            userRepository$loginSendMobileCode$1 = (UserRepository$loginSendMobileCode$1) continuationImpl;
            int i3 = userRepository$loginSendMobileCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$loginSendMobileCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$loginSendMobileCode$1 = new UserRepository$loginSendMobileCode$1(this, continuationImpl);
            }
        } else {
            userRepository$loginSendMobileCode$1 = new UserRepository$loginSendMobileCode$1(this, continuationImpl);
        }
        Object objM = userRepository$loginSendMobileCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$loginSendMobileCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objM);
            userRepository$loginSendMobileCode$1.label = 1;
            objM = com.ugreen.net.b.f29384a.M(map, userRepository$loginSendMobileCode$1);
            if (objM == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objM);
        }
        HttpResult httpResult = (HttpResult) objM;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(ContinuationImpl continuationImpl) {
        UserRepository$logout$1 userRepository$logout$1;
        if (continuationImpl instanceof UserRepository$logout$1) {
            userRepository$logout$1 = (UserRepository$logout$1) continuationImpl;
            int i3 = userRepository$logout$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$logout$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$logout$1 = new UserRepository$logout$1(this, continuationImpl);
            }
        } else {
            userRepository$logout$1 = new UserRepository$logout$1(this, continuationImpl);
        }
        Object objJ0 = userRepository$logout$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$logout$1.label;
        if (i10 == 0) {
            kotlin.f.b(objJ0);
            userRepository$logout$1.label = 1;
            objJ0 = com.ugreen.net.b.j0(userRepository$logout$1);
            if (objJ0 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objJ0);
        }
        HttpResult httpResult = (HttpResult) objJ0;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(Map map, ContinuationImpl continuationImpl) {
        UserRepository$mailFindPassword$1 userRepository$mailFindPassword$1;
        if (continuationImpl instanceof UserRepository$mailFindPassword$1) {
            userRepository$mailFindPassword$1 = (UserRepository$mailFindPassword$1) continuationImpl;
            int i3 = userRepository$mailFindPassword$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$mailFindPassword$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$mailFindPassword$1 = new UserRepository$mailFindPassword$1(this, continuationImpl);
            }
        } else {
            userRepository$mailFindPassword$1 = new UserRepository$mailFindPassword$1(this, continuationImpl);
        }
        Object objN = userRepository$mailFindPassword$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$mailFindPassword$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            userRepository$mailFindPassword$1.label = 1;
            objN = com.ugreen.net.b.f29384a.N(map, userRepository$mailFindPassword$1);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objN);
        }
        HttpResult httpResult = (HttpResult) objN;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(Map map, ContinuationImpl continuationImpl) {
        UserRepository$mailUpdatePassword$1 userRepository$mailUpdatePassword$1;
        if (continuationImpl instanceof UserRepository$mailUpdatePassword$1) {
            userRepository$mailUpdatePassword$1 = (UserRepository$mailUpdatePassword$1) continuationImpl;
            int i3 = userRepository$mailUpdatePassword$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$mailUpdatePassword$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$mailUpdatePassword$1 = new UserRepository$mailUpdatePassword$1(this, continuationImpl);
            }
        } else {
            userRepository$mailUpdatePassword$1 = new UserRepository$mailUpdatePassword$1(this, continuationImpl);
        }
        Object objO = userRepository$mailUpdatePassword$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$mailUpdatePassword$1.label;
        if (i10 == 0) {
            kotlin.f.b(objO);
            userRepository$mailUpdatePassword$1.label = 1;
            objO = com.ugreen.net.b.f29384a.O(map, userRepository$mailUpdatePassword$1);
            if (objO == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objO);
        }
        HttpResult httpResult = (HttpResult) objO;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(Map map, ContinuationImpl continuationImpl) {
        UserRepository$mobileCodeLogin$1 userRepository$mobileCodeLogin$1;
        if (continuationImpl instanceof UserRepository$mobileCodeLogin$1) {
            userRepository$mobileCodeLogin$1 = (UserRepository$mobileCodeLogin$1) continuationImpl;
            int i3 = userRepository$mobileCodeLogin$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$mobileCodeLogin$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$mobileCodeLogin$1 = new UserRepository$mobileCodeLogin$1(this, continuationImpl);
            }
        } else {
            userRepository$mobileCodeLogin$1 = new UserRepository$mobileCodeLogin$1(this, continuationImpl);
        }
        Object objP = userRepository$mobileCodeLogin$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$mobileCodeLogin$1.label;
        if (i10 == 0) {
            kotlin.f.b(objP);
            userRepository$mobileCodeLogin$1.label = 1;
            objP = com.ugreen.net.b.f29384a.P(map, userRepository$mobileCodeLogin$1);
            if (objP == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objP);
        }
        HttpResult httpResult = (HttpResult) objP;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(Map map, ContinuationImpl continuationImpl) {
        UserRepository$mobileFindPassword$1 userRepository$mobileFindPassword$1;
        if (continuationImpl instanceof UserRepository$mobileFindPassword$1) {
            userRepository$mobileFindPassword$1 = (UserRepository$mobileFindPassword$1) continuationImpl;
            int i3 = userRepository$mobileFindPassword$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$mobileFindPassword$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$mobileFindPassword$1 = new UserRepository$mobileFindPassword$1(this, continuationImpl);
            }
        } else {
            userRepository$mobileFindPassword$1 = new UserRepository$mobileFindPassword$1(this, continuationImpl);
        }
        Object objQ = userRepository$mobileFindPassword$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$mobileFindPassword$1.label;
        if (i10 == 0) {
            kotlin.f.b(objQ);
            userRepository$mobileFindPassword$1.label = 1;
            objQ = com.ugreen.net.b.f29384a.Q(map, userRepository$mobileFindPassword$1);
            if (objQ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objQ);
        }
        HttpResult httpResult = (HttpResult) objQ;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(Map map, ContinuationImpl continuationImpl) {
        UserRepository$mobilePasswordLogin$1 userRepository$mobilePasswordLogin$1;
        if (continuationImpl instanceof UserRepository$mobilePasswordLogin$1) {
            userRepository$mobilePasswordLogin$1 = (UserRepository$mobilePasswordLogin$1) continuationImpl;
            int i3 = userRepository$mobilePasswordLogin$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$mobilePasswordLogin$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$mobilePasswordLogin$1 = new UserRepository$mobilePasswordLogin$1(this, continuationImpl);
            }
        } else {
            userRepository$mobilePasswordLogin$1 = new UserRepository$mobilePasswordLogin$1(this, continuationImpl);
        }
        Object objR = userRepository$mobilePasswordLogin$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$mobilePasswordLogin$1.label;
        if (i10 == 0) {
            kotlin.f.b(objR);
            userRepository$mobilePasswordLogin$1.label = 1;
            objR = com.ugreen.net.b.f29384a.R(map, userRepository$mobilePasswordLogin$1);
            if (objR == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objR);
        }
        HttpResult httpResult = (HttpResult) objR;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(Map map, ContinuationImpl continuationImpl) {
        UserRepository$mobileRegister$1 userRepository$mobileRegister$1;
        if (continuationImpl instanceof UserRepository$mobileRegister$1) {
            userRepository$mobileRegister$1 = (UserRepository$mobileRegister$1) continuationImpl;
            int i3 = userRepository$mobileRegister$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$mobileRegister$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$mobileRegister$1 = new UserRepository$mobileRegister$1(this, continuationImpl);
            }
        } else {
            userRepository$mobileRegister$1 = new UserRepository$mobileRegister$1(this, continuationImpl);
        }
        Object objS = userRepository$mobileRegister$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$mobileRegister$1.label;
        if (i10 == 0) {
            kotlin.f.b(objS);
            userRepository$mobileRegister$1.label = 1;
            objS = com.ugreen.net.b.f29384a.S(map, userRepository$mobileRegister$1);
            if (objS == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objS);
        }
        HttpResult httpResult = (HttpResult) objS;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(Map map, ContinuationImpl continuationImpl) {
        UserRepository$mobileUpdatePassword$1 userRepository$mobileUpdatePassword$1;
        if (continuationImpl instanceof UserRepository$mobileUpdatePassword$1) {
            userRepository$mobileUpdatePassword$1 = (UserRepository$mobileUpdatePassword$1) continuationImpl;
            int i3 = userRepository$mobileUpdatePassword$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$mobileUpdatePassword$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$mobileUpdatePassword$1 = new UserRepository$mobileUpdatePassword$1(this, continuationImpl);
            }
        } else {
            userRepository$mobileUpdatePassword$1 = new UserRepository$mobileUpdatePassword$1(this, continuationImpl);
        }
        Object objT = userRepository$mobileUpdatePassword$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$mobileUpdatePassword$1.label;
        if (i10 == 0) {
            kotlin.f.b(objT);
            userRepository$mobileUpdatePassword$1.label = 1;
            objT = com.ugreen.net.b.f29384a.T(map, userRepository$mobileUpdatePassword$1);
            if (objT == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objT);
        }
        HttpResult httpResult = (HttpResult) objT;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(ContinuationImpl continuationImpl) {
        UserRepository$queryMergeExpiry$1 userRepository$queryMergeExpiry$1;
        if (continuationImpl instanceof UserRepository$queryMergeExpiry$1) {
            userRepository$queryMergeExpiry$1 = (UserRepository$queryMergeExpiry$1) continuationImpl;
            int i3 = userRepository$queryMergeExpiry$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$queryMergeExpiry$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$queryMergeExpiry$1 = new UserRepository$queryMergeExpiry$1(this, continuationImpl);
            }
        } else {
            userRepository$queryMergeExpiry$1 = new UserRepository$queryMergeExpiry$1(this, continuationImpl);
        }
        Object objU = userRepository$queryMergeExpiry$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$queryMergeExpiry$1.label;
        if (i10 == 0) {
            kotlin.f.b(objU);
            userRepository$queryMergeExpiry$1.label = 1;
            objU = com.ugreen.net.b.U(userRepository$queryMergeExpiry$1);
            if (objU == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objU);
        }
        HttpResult httpResult = (HttpResult) objU;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(Map map, ContinuationImpl continuationImpl) {
        UserRepository$registerSendEmailCode$1 userRepository$registerSendEmailCode$1;
        if (continuationImpl instanceof UserRepository$registerSendEmailCode$1) {
            userRepository$registerSendEmailCode$1 = (UserRepository$registerSendEmailCode$1) continuationImpl;
            int i3 = userRepository$registerSendEmailCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$registerSendEmailCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$registerSendEmailCode$1 = new UserRepository$registerSendEmailCode$1(this, continuationImpl);
            }
        } else {
            userRepository$registerSendEmailCode$1 = new UserRepository$registerSendEmailCode$1(this, continuationImpl);
        }
        Object objW = userRepository$registerSendEmailCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$registerSendEmailCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objW);
            userRepository$registerSendEmailCode$1.label = 1;
            objW = com.ugreen.net.b.f29384a.W(map, userRepository$registerSendEmailCode$1);
            if (objW == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objW);
        }
        HttpResult httpResult = (HttpResult) objW;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(Map map, ContinuationImpl continuationImpl) {
        UserRepository$registerSendMobileCode$1 userRepository$registerSendMobileCode$1;
        if (continuationImpl instanceof UserRepository$registerSendMobileCode$1) {
            userRepository$registerSendMobileCode$1 = (UserRepository$registerSendMobileCode$1) continuationImpl;
            int i3 = userRepository$registerSendMobileCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$registerSendMobileCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$registerSendMobileCode$1 = new UserRepository$registerSendMobileCode$1(this, continuationImpl);
            }
        } else {
            userRepository$registerSendMobileCode$1 = new UserRepository$registerSendMobileCode$1(this, continuationImpl);
        }
        Object objX = userRepository$registerSendMobileCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$registerSendMobileCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objX);
            userRepository$registerSendMobileCode$1.label = 1;
            objX = com.ugreen.net.b.f29384a.X(map, userRepository$registerSendMobileCode$1);
            if (objX == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objX);
        }
        HttpResult httpResult = (HttpResult) objX;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(Map map, ContinuationImpl continuationImpl) {
        UserRepository$revokeConsent$1 userRepository$revokeConsent$1;
        if (continuationImpl instanceof UserRepository$revokeConsent$1) {
            userRepository$revokeConsent$1 = (UserRepository$revokeConsent$1) continuationImpl;
            int i3 = userRepository$revokeConsent$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$revokeConsent$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$revokeConsent$1 = new UserRepository$revokeConsent$1(this, continuationImpl);
            }
        } else {
            userRepository$revokeConsent$1 = new UserRepository$revokeConsent$1(this, continuationImpl);
        }
        Object objY = userRepository$revokeConsent$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$revokeConsent$1.label;
        if (i10 == 0) {
            kotlin.f.b(objY);
            userRepository$revokeConsent$1.label = 1;
            objY = com.ugreen.net.b.f29384a.Y(map, userRepository$revokeConsent$1);
            if (objY == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objY);
        }
        HttpResult httpResult = (HttpResult) objY;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(ContinuationImpl continuationImpl) {
        UserRepository$revokeConsentSendCode$1 userRepository$revokeConsentSendCode$1;
        if (continuationImpl instanceof UserRepository$revokeConsentSendCode$1) {
            userRepository$revokeConsentSendCode$1 = (UserRepository$revokeConsentSendCode$1) continuationImpl;
            int i3 = userRepository$revokeConsentSendCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$revokeConsentSendCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$revokeConsentSendCode$1 = new UserRepository$revokeConsentSendCode$1(this, continuationImpl);
            }
        } else {
            userRepository$revokeConsentSendCode$1 = new UserRepository$revokeConsentSendCode$1(this, continuationImpl);
        }
        Object objZ = userRepository$revokeConsentSendCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$revokeConsentSendCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objZ);
            userRepository$revokeConsentSendCode$1.label = 1;
            objZ = com.ugreen.net.b.Z(userRepository$revokeConsentSendCode$1);
            if (objZ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objZ);
        }
        HttpResult httpResult = (HttpResult) objZ;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(ContinuationImpl continuationImpl) {
        UserRepository$updatePwdSendMailCode$1 userRepository$updatePwdSendMailCode$1;
        if (continuationImpl instanceof UserRepository$updatePwdSendMailCode$1) {
            userRepository$updatePwdSendMailCode$1 = (UserRepository$updatePwdSendMailCode$1) continuationImpl;
            int i3 = userRepository$updatePwdSendMailCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                userRepository$updatePwdSendMailCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                userRepository$updatePwdSendMailCode$1 = new UserRepository$updatePwdSendMailCode$1(this, continuationImpl);
            }
        } else {
            userRepository$updatePwdSendMailCode$1 = new UserRepository$updatePwdSendMailCode$1(this, continuationImpl);
        }
        Object objD0 = userRepository$updatePwdSendMailCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$updatePwdSendMailCode$1.label;
        if (i10 == 0) {
            kotlin.f.b(objD0);
            userRepository$updatePwdSendMailCode$1.label = 1;
            objD0 = com.ugreen.net.b.d0(userRepository$updatePwdSendMailCode$1);
            if (objD0 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objD0);
        }
        HttpResult httpResult = (HttpResult) objD0;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }
}
