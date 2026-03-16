package com.globalnotes.app.ui;

import com.globalnotes.app.util.SyncManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<SyncManager> syncManagerProvider;

  public MainActivity_MembersInjector(Provider<SyncManager> syncManagerProvider) {
    this.syncManagerProvider = syncManagerProvider;
  }

  public static MembersInjector<MainActivity> create(Provider<SyncManager> syncManagerProvider) {
    return new MainActivity_MembersInjector(syncManagerProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectSyncManager(instance, syncManagerProvider.get());
  }

  @InjectedFieldSignature("com.globalnotes.app.ui.MainActivity.syncManager")
  public static void injectSyncManager(MainActivity instance, SyncManager syncManager) {
    instance.syncManager = syncManager;
  }
}
