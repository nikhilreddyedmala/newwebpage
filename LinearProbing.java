import java.util.Arrays;

class LinearProbing{
    private int[] hashTable;
    private int size;
    private int count=0;
    private int EMPTY=-1;
    private int DELETED=-2;

    public LinearProbing(int size){
        this.size=size;
        hashTable= new int[size];
        Arrays.fill(hashTable, EMPTY);
    }

    private int hashFunction(int key){
        return  key%size;
    }

    private int findNextSlot(int index){
        while(hashTable[index]!=EMPTY && hashTable[index]!=DELETED){
            index = (index+1)%size;
        }  
        return index;   
    }

    public void insert(int key){
        if(count==size){
            System.out.println("Hashtable is full, we can't perform insertion");
            return;
        }

        int index=hashFunction(key);
        if(hashTable[index]!=EMPTY && hashTable[index]!=DELETED){
            index=findNextSlot(index);
        }
        hashTable[index]=key;
        count++;
        System.out.println("Inserted "+key+" at index: "+ index);
    }

    public boolean search(int key){
        int index= hashFunction(key);
        int originalIndex=index;
        while(hashTable[index]!=EMPTY){
            if(hashTable[index]==key){
                return true;
            }
            index = (index+1)%size;
            if(index==originalIndex){
                break;
            }
        }
        return false;
    }

    public static void main(String[] args){
        LinearProbing lp = new LinearProbing(10);
        lp.insert(10);
        lp.insert(20);
        lp.insert(30);
        lp.insert(25);
        System.out.println(lp.search(20));
        System.out.println(lp.search(40));
    }
}