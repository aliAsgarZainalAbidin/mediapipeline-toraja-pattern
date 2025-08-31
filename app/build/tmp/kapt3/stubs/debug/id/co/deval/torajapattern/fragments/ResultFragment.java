package id.co.deval.torajapattern.fragments;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0018\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010\'\u001a\u00020\u0016H\u0016J\u001a\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020\u0016H\u0002J\u0010\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u000200H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\u00a8\u00062"}, d2 = {"Lid/co/deval/torajapattern/fragments/ResultFragment;", "Landroidx/fragment/app/Fragment;", "Lid/co/deval/torajapattern/ObjectDetectorHelper$DetectorListener;", "()V", "_binding", "Lid/co/deval/torajapattern/databinding/FragmentResultBinding;", "backgroundExecutor", "Ljava/util/concurrent/ScheduledExecutorService;", "binding", "getBinding", "()Lid/co/deval/torajapattern/databinding/FragmentResultBinding;", "hasNavigated", "", "objectDetectorHelper", "Lid/co/deval/torajapattern/ObjectDetectorHelper;", "resultViewModel", "Lid/co/deval/torajapattern/fragments/ResultViewModel;", "getResultViewModel", "()Lid/co/deval/torajapattern/fragments/ResultViewModel;", "resultViewModel$delegate", "Lkotlin/Lazy;", "detectError", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onError", "error", "", "errorCode", "", "onResults", "resultBundle", "Lid/co/deval/torajapattern/ObjectDetectorHelper$ResultBundle;", "onResume", "onViewCreated", "view", "runDetectionOnImage", "uri", "Landroid/net/Uri;", "startSwipeAnimation", "updateDisplayView", "mediaType", "Lid/co/deval/torajapattern/util/MediaType;", "Companion", "app_debug"})
public final class ResultFragment extends androidx.fragment.app.Fragment implements id.co.deval.torajapattern.ObjectDetectorHelper.DetectorListener {
    @org.jetbrains.annotations.Nullable()
    private id.co.deval.torajapattern.databinding.FragmentResultBinding _binding;
    private java.util.concurrent.ScheduledExecutorService backgroundExecutor;
    private id.co.deval.torajapattern.ObjectDetectorHelper objectDetectorHelper;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy resultViewModel$delegate = null;
    private boolean hasNavigated = false;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAG = "ResultFragment";
    @org.jetbrains.annotations.NotNull()
    public static final id.co.deval.torajapattern.fragments.ResultFragment.Companion Companion = null;
    
    public ResultFragment() {
        super();
    }
    
    private final id.co.deval.torajapattern.databinding.FragmentResultBinding getBinding() {
        return null;
    }
    
    private final id.co.deval.torajapattern.fragments.ResultViewModel getResultViewModel() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    public void onResume() {
    }
    
    private final void startSwipeAnimation() {
    }
    
    private final void runDetectionOnImage(android.net.Uri uri) {
    }
    
    private final void updateDisplayView(id.co.deval.torajapattern.util.MediaType mediaType) {
    }
    
    @java.lang.Override()
    public void onError(@org.jetbrains.annotations.NotNull()
    java.lang.String error, int errorCode) {
    }
    
    private final void detectError() {
    }
    
    @java.lang.Override()
    public void onResults(@org.jetbrains.annotations.NotNull()
    id.co.deval.torajapattern.ObjectDetectorHelper.ResultBundle resultBundle) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lid/co/deval/torajapattern/fragments/ResultFragment$Companion;", "", "()V", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}