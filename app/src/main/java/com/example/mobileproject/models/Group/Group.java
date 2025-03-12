package com.example.mobileproject.models.Group;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.ArrayList;
import java.util.List;

@Entity(tableName = "groups")
public final class Group implements Parcelable{

    @PrimaryKey
    @NonNull
    private String id;
    @NonNull
    private String name;
    @NonNull
    private String owner;
    private List<String> members;
    private List<String> idPosts;

    /**
     * Default Constructor
     */
    public Group(){
        this.id = "";
        this.name = "";
        this.owner = "";
    }

    /**
     * Copy constructor
     */
    public Group(Group g){
        this.id = g.getId();
        this.name = g.getName();
        this.owner = g.getOwner();
        this.members = g.getMembers();
        this.idPosts = g.getIdPosts();
    }

    /**
     * Normal constructor
     */
    public Group(@NonNull String id, @NonNull String owner, @NonNull String name, List<String> members,
                 List<String> idPosts) {
        this.id = id;
        this.name = name;
        this.owner = owner;
        setMembers(members);
        setIdPosts(idPosts);
    }

    /**
     * Cosrtuttore da Parcel. Al momento di comodo, modificare se necessario
     */
    private Group(Parcel in) {
        this.id = "";
    }

    //Getters
    @NonNull
    public String getId() {
        return id;
    }
    @NonNull
    public String getName() {
        return name;
    }
    public List<String> getMembers() {
        return members == null ? null : new ArrayList<>(members);
    }
    @NonNull
    public String getOwner() {
        return owner;
    }
    public List<String> getIdPosts() {
        return idPosts == null ? null : new ArrayList<>(idPosts);
    }

    //Setters
    public void setMembers(List<String> members) {
        this.members = members == null ? null : new ArrayList<>(members);
    }
    public void setName(@NonNull String name) {
        this.name = name;
    }
    public void setOwner(@NonNull String owner) {
        this.owner = owner;
    }
    public void setId(@NonNull String id) {
        this.id = id;
    }
    public void setIdPosts(List<String> idPosts) {
        this.idPosts = idPosts;
    }

    // Classi/Metodi per l'implementazione di Parcelable
    public static final Creator<Group> CREATOR = new Creator<Group>() {
        @Override
        public Group createFromParcel(Parcel in) {
            return new Group(in);
        }

        @Override
        public Group[] newArray(int size) {
            return new Group[size];
        }
    };
    /**
     * Implementazione di comodo. Modificarlo appena serve.
     */
    @Override
    public int describeContents() {
        return 0;
    }

    /**
     * Implementazione di comodo. Modificarlo appena serve.
     */
    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {

    }
}