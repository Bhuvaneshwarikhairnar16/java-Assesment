package com.jsp.assessment;

	import java.util.ArrayList;
	import java.util.BitSet;
	import java.util.List;

	public class CampusParking {

	    
	    static List<Integer> freeSpots(int capacity, List<Integer> occupied) {
	        BitSet taken = new BitSet(capacity + 1);
	        for (int slot : occupied) {
	            taken.set(slot); // setting a duplicate again has no effect
	        }

	        List<Integer> free = new ArrayList<>();
	        for (int slot = 1; slot <= capacity; slot++) {
	            if (!taken.get(slot)) {
	                free.add(slot);
	            }
	        }
	        return free;
	    }

	    public static void main(String[] args) {      
	        assert freeSpots(6, List.of(1, 3, 3, 5)).equals(List.of(2, 4, 6));      
	        assert freeSpots(3, List.of(3, 1, 2, 1)).equals(List.of());

	        assert freeSpots(0, List.of()).equals(List.of());

	       
	        assert freeSpots(3, List.of()).equals(List.of(1, 2, 3));

	      
	        List<Integer> input = new ArrayList<>(List.of(5, 1, 5));
	        freeSpots(5, input);
	        assert input.equals(List.of(5, 1, 5));

	        assert freeSpots(1_000_000, List.of(1, 1_000_000)).size() == 999_998;

	        System.out.println("All tests passed");
	    }
	}