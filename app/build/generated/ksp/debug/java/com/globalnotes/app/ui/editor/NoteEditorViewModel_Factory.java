package com.globalnotes.app.ui.editor;

import com.globalnotes.app.domain.repository.AuthRepository;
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
public final class NoteEditorViewModel_Factory implements Factory<NoteEditorViewModel> {
  private final Provider<NoteRepository> noteRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public NoteEditorViewModel_Factory(Provider<NoteRepository> noteRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.noteRepositoryProvider = noteRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public NoteEditorViewModel get() {
    return newInstance(noteRepositoryProvider.get(), authRepositoryProvider.get());
  }

  public static NoteEditorViewModel_Factory create(Provider<NoteRepository> noteRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new NoteEditorViewModel_Factory(noteRepositoryProvider, authRepositoryProvider);
  }

  public static NoteEditorViewModel newInstance(NoteRepository noteRepository,
      AuthRepository authRepository) {
    return new NoteEditorViewModel(noteRepository, authRepository);
  }
}
