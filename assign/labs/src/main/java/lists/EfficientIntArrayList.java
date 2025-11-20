package lists;

public class EfficientIntArrayList implements IntList {
    private int[] values;
    private int len;

    public EfficientIntArrayList(){
        values = new int[10];
        len = 0;
    }

    public boolean contains(int value){
        for(int i=0; i<len; i++){
            if(values[i] == value){
                return true;
            }
        }
        return false;
    }

    public void append(int value){
        if (len==values.length){
            int[] newValues = new int[values.length*2];
            for (int i =0; i<len;i++){
                newValues[i] = values[i];
            }
            values = newValues;
        }
        values[len] = value;
        len++;
    }

    public int length(){
        return len;
    }
}
