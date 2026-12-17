package ow.toleen.totoow.ViewModel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import ow.toleen.totoow.Model.MyUserTable.MyUser;
import ow.toleen.totoow.repositores.MyUserRepository;

public class MyUserViewModel extends AndroidViewModel {
    private MyUserRepository repository;
    private LiveData<List<MyUser>> allusers;

    public MyUserViewModel(@NonNull Application application) {
        super(application);
        repository = new MyUserRepository(application);
        allusers = repository.getAllUsers();
    }
    public  LiveData <MyUser> login(String email, String password) {
        return repository.login(email, password);
    }
    public LiveData<MyUser> registerUser (MyUser user ) {
        return repository.registerUser(user);
    }
}

