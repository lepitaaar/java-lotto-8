package lotto;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Lotto {
    private final List<LottoNumber> numbers;

    public Lotto(List<Integer> numbers) {
        List<LottoNumber> mapNumbers = numbers.stream().map(LottoNumber::new).toList();
        validate(mapNumbers);
        this.numbers = mapNumbers;
    }

    private void validate(List<LottoNumber> numbers) {
        validateNumbersSize(numbers);
        validateDuplicationNumbers(numbers);
    }

    private void validateNumbersSize(List<LottoNumber> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplicationNumbers(List<LottoNumber> numbers) {
        Set<Integer> uniqueNumbers = numbers.stream().map(LottoNumber::getNumber).collect(Collectors.toSet());
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    public List<LottoNumber> getNumbers() {
        return this.numbers;
    }

    public int getSameOrdinaryLottoNumberCount(List<LottoNumber> lottoNumbers) {
        List<Integer> numbers = this.numbers.stream()
                .map(LottoNumber::getNumber)
                .toList();

        long sameCount = lottoNumbers.stream()
                .map(LottoNumber::getNumber)
                .filter(numbers::contains)
                .count();

        return (int) sameCount;
    }

    public void getSameBonusLottoNumber(List<LottoNumber> lottoNumbers) {

    }
}
