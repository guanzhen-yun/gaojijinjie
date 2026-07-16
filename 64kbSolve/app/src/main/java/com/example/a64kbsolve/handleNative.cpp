//要捕获的信号类型
const int handledSignals[] = {
        SIGFPE, SIGSEGV, SIGABRT, SIGFPE, SIGILL, SIGBUG, SIGIPE, SIGSTKFLT
};

//信号类型的个数
const int handledSignalsNum = sizeof(handledSignals) / sizeof(handledSignals[0]);

struct sigaction old_handlers[handledSignalsNum];

void initCrashHandler() {
    struct sigaction handler;
    memset(&handler, 0, sizeof(sigaction));
    handler.sa_sigaction = my_handler;
    handler.sa_flags = SA_RESETHAND;

    #define CATCH_SIG(X) sigaction(handledSignals[X], &handler, &old_handlers[X])

    for (int i = 0; i < handledSignalsNum; ++i) {
        CATCH_SIG(handledSignals[i]);
    }
}

