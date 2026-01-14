package com.example.myapplication.presentation.viewModels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.domain.entity.BlackLightScreenState;
import com.example.myapplication.domain.entity.ColorEntity;

import java.util.Random;
import java.util.concurrent.TimeUnit;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.CompositeDisposable;

public class BlackLightViewModel extends ViewModel {
    private final MutableLiveData<BlackLightScreenState> _screenState = new MutableLiveData<>(new BlackLightScreenState());
    public LiveData<BlackLightScreenState> getScreenState() {
        return _screenState;
    }
    private final CompositeDisposable disposables = new CompositeDisposable();
    private boolean userInteraction = true;
    public void init() {
        disposables.add(
                Observable.concat(
                                Observable.just(0L),
                                Observable.interval(2, TimeUnit.SECONDS)
                        )
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(aLong -> tick(), Throwable::printStackTrace)
        );
    }

    private void tick() {
        BlackLightScreenState current = _screenState.getValue();
        if (current == null) return;

        if (!userInteraction) {
            current.setGameOver(true);
        } else {
            userInteraction = false;
            int position = new Random().nextInt(4);
            current.changeColor(position);
        }
        updateScreenState();
    }

    public void checkResult(int position) {
        userInteraction = true;
        BlackLightScreenState current = _screenState.getValue();
        if (current == null) return;
        if (current.getStatusColor().get(position).equals(ColorEntity.GREY)) {
            current.increaseScore();
            updateScreenState();
        } else {
            disposables.clear();
            current.setGameOver(true);
            updateScreenState();
        }
    }

    void updateScreenState() {
        BlackLightScreenState current = _screenState.getValue();
        if (current == null) return;
        BlackLightScreenState newState =
                BlackLightScreenState.getCurrentState(
                        current.getStatusColor(),
                        current.getScore(),
                        current.isGameOver()
                );
        _screenState.setValue(newState);
    }

    @Override
    protected void onCleared() {
        disposables.clear();
        super.onCleared();
    }

    public void restart() {
        BlackLightScreenState current = _screenState.getValue();
        if (current == null) return;
        BlackLightScreenState newState = new BlackLightScreenState();
        _screenState.setValue(newState);
        init();
    }
}
