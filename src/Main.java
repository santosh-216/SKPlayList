import java.sql.SQLOutput;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.*;

import static java.lang.System.exit;

public class Main {
    public static void main(String[] args) {
        Album album1 = new Album("RRR","MM Keeravani");
        album1.addSong("Naatu",4.2);
        album1.addSong("Dosti",4.3);
        album1.addSong("komaram",3.6);

        Album album2 = new Album("Pushpa","DSP");
        album2.addSong("Saami",4.2);
        album2.addSong("Srivalli",4.3);
        album2.addSong("Eyy",3.6);

        // find song
        if(album1.findSong("Dosti")){
            System.out.println("song is present");
        }
        else{
            System.out.println("song is not present");
        }

        if(album2.findSong("kamaram")){
            System.out.println("song is present");
        }
        else{
            System.out.println("song is not present");
        }

        //create a playList

        LinkedList<Song> myPlayList = new LinkedList<>();
        album1.addedToPlayListFromAlbum("Naatu",myPlayList);
        album1.addedToPlayListFromAlbum("Dosti",myPlayList);
        album1.addedToPlayListFromAlbum(3,myPlayList);
        album1.addedToPlayListFromAlbum(5,myPlayList);//wrong song idx

        album2.addedToPlayListFromAlbum("Saami",myPlayList);
        album2.addedToPlayListFromAlbum(2,myPlayList);

        play(myPlayList);


    }

    public static void play(LinkedList<Song>myPlayList){
        Scanner sc = new Scanner(System.in);
        ListIterator<Song> itr = myPlayList.listIterator();

        // if our play list is empty
        if(!itr.hasNext()){
            System.out.println("playList is Empty");
            return;
        }

        System.out.println("playing");
        System.out.println(itr.next());
        boolean wasNext = true;
        printMenu();

        while (true){
            System.out.println("Enter your option");
            int option = sc.nextInt();

            switch (option){
                //play next song
                case 1:
                    if(wasNext == false){
                        itr.next();
                        wasNext = true;
                    }

                    if(itr.hasNext()){
                        System.out.println("Now playing: ");
                        System.out.println(itr.next());
                        wasNext = true;
                    }
                    else{
                        System.out.println("You have reached the end of the playlist");
                    }
                    break;
                //play previous song
                case 2:
                    if(wasNext == true){
                        itr.previous();
                        wasNext = false;
                    }
                    if(itr.hasPrevious()){
                        System.out.println("now playing");
                        System.out.println(itr.previous());
                        wasNext = false;
                    }
                    else{
                        System.out.println("You are at the starting of the playlist");
                    }
                    break;

                //play(repeat) current song

                case 3:
                    if(wasNext == true){
                        if(itr.hasPrevious()){
                            System.out.println("now playing");
                            System.out.println(itr.previous());
                        }
                        wasNext = false;
                    }
                    else{
                        if(itr.hasNext()){
                            System.out.println("now playing");
                            System.out.println(itr.next());
                        }
                        wasNext = true;
                    }
                    break;

                //show all songs in playList
                case 4:
                    printSongs(myPlayList);
                    break;

                    //delete the  song
                case 5:
                    if (myPlayList.size() > 0) {

                        itr.remove();
                        System.out.println("Current song deleted.");

                        if (itr.hasNext()) {
                            System.out.println("Now playing:");
                            System.out.println(itr.next());
                            wasNext = true;
                        }
                        else if (itr.hasPrevious()) {
                            System.out.println("Now playing:");
                            System.out.println(itr.previous());
                            wasNext = false;
                        }
                        else {
                            System.out.println("Playlist is now empty.");
                        }
                    }
                    break;


                    //show menu again
                case 6:
                    printMenu();
                    break;
                //exit
                case 7:
                    exit(0);


            }
        }
    }

    public static void printSongs(LinkedList<Song> myPlayList){
        for(Song s: myPlayList){
            System.out.println(s);
        }
        return;
    }

    public static void printMenu(){
        System.out.println("1. Play next song");
        System.out.println("2. Play previous song");
        System.out.println("3. Repeat the current song");
        System.out.println("4. Show all songs in playlist");
        System.out.println("5. delete the current song");
        System.out.println("6. Show the menu again");
        System.out.println("7. Exit");
    }
}
