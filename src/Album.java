import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Album {
    private String name;
    private String artist;
    private List<Song> songs;
    public Album() {
    }

    public Album(String name, String artist) {
        this.name = name;
        this.artist = artist;
        this.songs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }


    public boolean findSong(String tittle){
        for(Song s : songs){
            if(s.getTitle().equals(tittle)){
                return true;
            }
        }
        return false;
    }

    public boolean addSong(String tittle,double duration){
        if(!findSong((tittle))){
            this.songs.add(new Song(tittle,duration));
            System.out.println("the song is added...!");
            return true;
        }
        System.out.println("the song is already presented in the album");
        return false;
    }


    public boolean addedToPlayListFromAlbum(String title,LinkedList<Song>myPlayList){
        if(findSong(title)){
            for(Song s : this.songs){
                if(s.getTitle().equals(title)){
                    myPlayList.add(s);
                    System.out.println("Congrats!! Song has been added to your playlist");
                    return true;
                }
            }
        }
        System.out.println("Sorry! The song is not present in the album");
        return false;
    }

    //method overloading

    public boolean addedToPlayListFromAlbum(int idx,LinkedList<Song>myPlayList){
        idx = idx-1;

        if(idx>=0 && idx<this.songs.size()){
            myPlayList.add(this.songs.get(idx));
            System.out.println("Congrats! Song has been added");
            return true;
        }
        System.out.println("Invalid song number!!");
        return false;
    }
}
