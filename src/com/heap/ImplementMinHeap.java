package com.heap;

public class ImplementMinHeap {
    static int arr[];
    static int size;

    public static void main(String[] args) {
        arr = new int[10];
        size = 0;

        insert(1);
        insert(2);

//        System.out.println(getMin());

        insert(5);
        insert(3);
        insert(6);
        insert(9);


//        System.out.println(getMin());

//        insert(24);
        for(int ele: arr){
            System.out.print(ele + " ");
        }
        System.out.println(getMin());
    }

    private static void extractMin() {
        int temp = arr[0];
        arr[0] = arr[size - 1];
        size--;
        reArrange(0);
    }

    private static void reArrange(int indx) {
        int leftIndx = (2 * indx) + 1;
        int rightIndx = (2 * indx) + 2;

        if(leftIndx >= size && rightIndx >= size){
            return ;
        }
        int smallestIndx = indx;
        if(leftIndx < size && arr[leftIndx] < arr[smallestIndx]){
            smallestIndx = leftIndx;
        }

        if(rightIndx < size && arr[rightIndx] < arr[smallestIndx]){
            smallestIndx = rightIndx;
        }

        int temp = arr[indx];
        arr[indx] = arr[smallestIndx];
        arr[smallestIndx] = temp;

        reArrange(smallestIndx);
    }

    private static int getMin() {
        return arr[0];
    }

    private static void insert(int ele) {
        arr[size] = ele;
        int indx = size;
        int parentIndx = (indx - 1) / 2;
        while(parentIndx >= 0 && arr[parentIndx] > arr[indx]){
            int temp = arr[parentIndx];
            arr[parentIndx] = arr[indx];
            arr[indx] = temp;

            temp = parentIndx;
            parentIndx = (indx - 1) / 2;
            indx = temp;
        }
        size++;
    }
}
