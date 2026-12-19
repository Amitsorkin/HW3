package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
    		for (Character key : dict.keySet()) {
				Map<String, Integer> counts = new HashMap<>();
				if (result.containsKey(key)) {
					continue;
				}
				for (Map<Character, Set<String>> dict2 : mapsList) {
					if (dict2.containsKey(key)) {
						for (String word : dict2.get(key)) {
							counts.put(word, counts.getOrDefault(word, 0) + 1);
							}
						}
					}
				int max = 0;

				for (int count : counts.values()) {
    				if (count > max) {
        				max = count;
    				}
				}

				result.put(key, max);
			}
        
    	}
					return result;
	}				



	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator<Integer> comparator = new Comparator<Integer>() {
    		@Override
    		public int compare(Integer a, Integer b) {
			if (Math.cos(a % p) < Math.cos(b % p)) {
				return -1;
			}
			if (Math.cos(a % p) > Math.cos(b % p)) {
				return 1;
			}
			return 0;
    		}
		};
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, comparator);
		return result;
	}
}
