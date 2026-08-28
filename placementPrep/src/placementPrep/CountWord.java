package placementPrep;

public class CountWord {
	public static void main(String[] args) {
		//Count the number of words in a sentence.
		String str="Java is easy to learn";
		int count=0;
		boolean inword=false;
		
		for(char c : str.toCharArray()) {
			if(c!=' '&& !inword) {
				count++;
				inword=true;
			}else if(c== ' '){
				inword=false;
			}
		}
		System.out.println(count);
		//split
		if (str == null || str.trim().isEmpty()) {
			System.out.println(0);
			return;
		}

		String[] words = str.trim().split("\\s+");
		System.out.println(words.length);
	}
	}

