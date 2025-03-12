package com.example.mobileproject.dataLayer.sources;

import android.util.Log;

import com.example.mobileproject.models.Group.Group;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe per il recupero dei dati da remoto. L'utilizzo attuale
 *
 * @implNote Pensata per gruppi di piccole dimensioni. Per dimensioni consistenti potrebbe essere
 * necessario un adattamento (la lancio lì: potrebbe essere a pagamento?)
 */
public final class GroupRemoteSource extends GeneralGroupRemoteSource{
    FirebaseFirestore db;
    DocumentReference refUser;

    public GroupRemoteSource(){
        db = FirebaseFirestore.getInstance();
        refUser = db.collection("utenti").document(FirebaseAuth.getInstance().getCurrentUser().getUid());
    }

    /**
     * Recupero dei gruppi di cui l'utente è un membro
     */
    public void retrieveGroups(){
        db.collection("gruppi")
                .whereArrayContains("membri", refUser)
                .get()
                .addOnCompleteListener(task -> {
                    if(task.isSuccessful()){

                    } else {
                        c.onFailure(task.getException());
                    }
                });
    }
    /**
     * Recupero dei gruppi creati dall'utente (sincronizzazione)
     */
    public void retrieveOwnedGroups(){
        db.collection("gruppi")
                .whereEqualTo("proprietario", refUser)
                .get()
                .addOnCompleteListener(task -> {
                    if(task.isSuccessful()) {
                        /*List<Group> res = new ArrayList<>();
                        for (QueryDocumentSnapshot i : task.getResult()){
                            Group g = new Group(i.getId(),)
                        }*/
                        c.onSuccess();
                    } else {
                        c.onFailure(task.getException());
                    }});
    }
}