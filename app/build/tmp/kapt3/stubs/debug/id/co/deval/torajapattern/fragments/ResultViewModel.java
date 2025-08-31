package id.co.deval.torajapattern.fragments;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010\u001d\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\u000e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\fJ\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\f8F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006%"}, d2 = {"Lid/co/deval/torajapattern/fragments/ResultViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_currentActivePattern", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lid/co/deval/torajapattern/util/PatternType;", "_patternList", "", "_patternMap", "", "", "_uri", "Landroid/net/Uri;", "currentActivePattern", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentActivePattern", "()Lkotlinx/coroutines/flow/StateFlow;", "currentUri", "getCurrentUri", "()Landroid/net/Uri;", "patternList", "getPatternList", "patternMap", "getPatternMap", "()Ljava/util/Map;", "loadPatternLabels", "", "appContext", "Landroid/content/Context;", "setPatternList", "patterns", "setUri", "uri", "updateActivePattern", "position", "", "Companion", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ResultViewModel extends androidx.lifecycle.ViewModel {
    private android.net.Uri _uri;
    private java.util.Map<java.lang.String, java.lang.String> _patternMap;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<id.co.deval.torajapattern.util.PatternType>> _patternList = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<id.co.deval.torajapattern.util.PatternType>> patternList = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<id.co.deval.torajapattern.util.PatternType> _currentActivePattern = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<id.co.deval.torajapattern.util.PatternType> currentActivePattern = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAG = "ResultViewModel";
    @org.jetbrains.annotations.NotNull()
    public static final id.co.deval.torajapattern.fragments.ResultViewModel.Companion Companion = null;
    
    @javax.inject.Inject()
    public ResultViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<id.co.deval.torajapattern.util.PatternType>> getPatternList() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<id.co.deval.torajapattern.util.PatternType> getCurrentActivePattern() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, java.lang.String> getPatternMap() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.net.Uri getCurrentUri() {
        return null;
    }
    
    public final void setPatternList(@org.jetbrains.annotations.NotNull()
    java.util.List<id.co.deval.torajapattern.util.PatternType> patterns) {
    }
    
    public final void setUri(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    public final void loadPatternLabels(@org.jetbrains.annotations.NotNull()
    android.content.Context appContext) {
    }
    
    public final void updateActivePattern(int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lid/co/deval/torajapattern/fragments/ResultViewModel$Companion;", "", "()V", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}