package homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LottoNum0821 {
	public static void main(String[] args) {
		
		//저장할 저장소를 List를 사용하여 만들기.
		List<Integer> lotto = new ArrayList<>();
		
		//랜덤 값을 만들수 있는 객체 만들기
		Random random = new Random();
		
		// 6자리 뽑기 (6자리가 뽑힐때 까지 반복하기)
		while(lotto.size()<6) {
			int num = random.nextInt(45)+1; //1-45
			
			//뽑히지 않은 숫자를 추가하기 
			if(!lotto.contains(num)) {
				lotto.add(num);
			}
		}
		System.out.println("당첨 번호 : " + lotto);
	} 
}
