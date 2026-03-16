package com.globalnotes.app.ui.folder;

import com.globalnotes.app.domain.repository.NoteRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class FolderViewModel_Factory implements Factory<FolderViewModel> {
  private final Provider<NoteRepository> noteRepositoryProvider;

  public FolderViewModel_Factory(Provider<NoteRepository> noteRepositoryProvider) {
    this.noteRepositoryProvider = noteRepositoryProvider;
  }

  @Override
  public FolderViewModel get() {
    return newInstance(noteRepositoryProvider.get());
  }

  public static FolderViewModel_Factory create(Provider<NoteRepository> noteRepositoryProvider) {
    return new FolderViewModel_Factory(noteRepositoryProvider);
  }

  public static FolderViewModel newInstance(NoteRepository noteRepository) {
    return new FolderViewModel(noteRepository);
  }
}
