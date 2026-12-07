import java.util.*;
import javax.sound.sampled.*;
import java.io.File;

class Song 
{
    String name;
    int duration;
    Song next;
    Song prev; 
    String playSong;
    int id;
    Song(int id, String name , String playSong, int duration)
    {
        this.name  = name;
        this.id = id;
        this.playSong = playSong;
        this.duration = duration;
        this.next = null;
        this.prev = null;
    }
}

class PlayList
{


    Song head; 
    Song tail;
    Song curr;
    Clip clip;
    int ind = 0;

    ArrayList<Song> arr = new ArrayList<>();
    public void addSong(int id, String song_name, String playSong, int duration)
    {
        Song nn = new Song(id, song_name , playSong, duration); 
        if(head == null)
        {
            head = nn;
            tail = nn; 
            curr = null;
        }
        else
        {
            tail.next = nn;
            nn.prev = tail;
            nn.next = null;
            tail = nn;
            
        }
        arr.add(nn);
        
    }

   public void playSong(String path)
{
    try
    {
        // STOP previous song
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }

        File file = new File(path);

        if (!file.exists())
        {
            System.out.println("File not found");
            return;
        }

        AudioInputStream audio = AudioSystem.getAudioInputStream(file);

        clip = AudioSystem.getClip();
        clip.open(audio);
        clip.start();

    }
    catch(Exception e)
    {
        e.printStackTrace();
    }
}

    public void display()
    {
        Song temp = head;

        while(temp!= null )
        {
            System.out.println(temp.name);
            
            temp = temp.next;
           
        }
    }


   
    int index = 0;
    
    public boolean playNext() throws InterruptedException
    {
         
        Song temp = head;
        if(head == null)
        {
            System.out.println("PlayList is Empty!!");
            return false;
        }
        else 
        {
       
            if(index >= arr.size())
            {
                Collections.shuffle(arr);
                index = 0;


            }
         
            curr = arr.get(index); 
          
            System.out.println(curr.name + "...."); 
            playSong(curr.playSong); 
            Thread.sleep(curr.duration*1000); 

             index++;
            return true; 
            
        }
        
        // if(curr == null)
        // {
        //     curr = head;
        //     System.out.println(curr.name + "...");
        //     playSong(curr.playSong);
        //     Thread.sleep(curr.duration*1000);
        //     return true;
        // }
        // else if(curr.next != null){
        //     curr = curr.next;
        //     System.out.println(curr.name + "...");
        //     playSong(curr.playSong);
        //     Thread.sleep(curr.duration*1000);
        //     return true;
        // }
        // else{
        //     curr = temp; // head conncetion
        //      System.out.println(curr.name + "...");
        //     playSong(curr.playSong);
        //     Thread.sleep(curr.duration*1000);
        //     return true;
        // }
    }

    public boolean playPrev() throws InterruptedException
    {
        if(head == null)
        {
            System.out.println("PlayList is Empty!!");
            return false;
            
        }

        else 
        {
         
             index -= 2;
            if(index < 0) 
            {
                Collections.shuffle(arr); 
                index = arr.size()-1;
            }
           
            
           
            curr = arr.get(index); 
           
            System.out.println(curr.name + "...");
            playSong(curr.playSong);
            Thread.sleep(curr.duration*1000); 

            index++;
            return true; 
            
        }
    //     if(curr == null)
    //     {
    //         curr = tail;
    //         System.out.println(curr.name + "...");
    //         playSong(curr.playSong) ;
    //         Thread.sleep(curr.duration*1000);
    //         return true;
    //     }

    //     else if(curr.prev != null)
    //     {
    //         curr = curr.prev;
    //         System.out.println(curr.name + "...");
    //         playSong(curr.playSong) ;
    //         Thread.sleep(curr.duration*1000);
    //         return true;
    //     }
    //    else{
    //             curr = tail;
    //              System.out.println(curr.name + "...");
    //              playSong(curr.playSong);
    //              Thread.sleep(curr.duration*1000);
    //             return true;
    //    }
      

    }

    public static void main(String[] args) throws InterruptedException
    {

        Scanner sc = new Scanner(System.in);

        PlayList pl = new PlayList();

        pl.addSong(1,"Song-A", "C:\\Users\\shrav_xhui\\OneDrive\\Desktop\\wavefile(f).wav", 2);
        pl.addSong(2,"Song-B" ,"C:\\Users\\shrav_xhui\\OneDrive\\Desktop\\wavefile(e).wav", 2);
        pl.addSong(3,"Song-C" , "C:\\Users\\shrav_xhui\\OneDrive\\Desktop\\wavfile(b).wav", 3);
        pl.addSong(4,"Song-D" , "C:\\Users\\shrav_xhui\\OneDrive\\Desktop\\wavfile(0).wav", 3);
        
        System.out.println("List Of Songs");
        pl.display(); 

         Collections.shuffle(pl.arr); 

        // pl.curr = pl.head;

       

        while( true )
        {
             System.out.println(">>Next || <<Prev || exit");
            String res = sc.nextLine();

            if( (res.toLowerCase()).equals("next"))
            {
            System.out.print("Curently Playing" + " ");
            pl.playNext() ;
            
            }
            else if( (res.toLowerCase()).equals("prev") ) 
            {
                 System.out.println("Playing a Previous Song " + " ");
                pl.playPrev() ;
            }
            else{
                break;
            }
        } 
        
        
       

    }
}

