package service;

import entity.NounDefinition;
import entity.Pronunciation;
import entity.Word;
import org.junit.jupiter.api.*;

import java.io.File;
import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class DictionaryTest {

    private Dictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = Dictionary.instance();
    }

    @Test
    @Order(1)
    @DisplayName("Test 1: Kiểm tra tính chất Singleton (Chỉ có 1 instance duy nhất)")
    void testSingletonBehavior() {
        Dictionary anotherInstance = Dictionary.instance();
        assertSame(dictionary, anotherInstance, "Hai biến gọi instance() phải trỏ cùng về 1 ô nhớ");
    }

    @Test
    @Order(2)
    @DisplayName("Test 2: Thêm từ mới và tra cứu lại (Kiểm tra Case-Insensitive)")
    void testDefineAndLookup() {
        String testKw = "unittest_dog";
        Pronunciation p = new Pronunciation("/dɒɡ/");

        dictionary.define(testKw, p);

        // Cố tình tra bằng chữ IN HOA để xem Map có thông minh tự hạ về chữ thường không
        Word foundWord = dictionary.lookup("UNITTEST_DOG");

        assertNotNull(foundWord, "Từ vừa thêm tra lại không được phép null");
        assertEquals("unittest_dog", foundWord.getKeyword());
        assertEquals(1, foundWord.getDefinitions().size());

        // Dọn dẹp rác sau test
        dictionary.drop(testKw);
    }

    @Test
    @Order(3)
    @DisplayName("Test 3: Thuật toán tự động sắp xếp Alphabet A->Z trong LinkedList")
    void testAlphabeticalInsertion() {
        /* Cố tình bơm vào danh sách theo thứ tự lộn xộn: B -> A -> C */
        dictionary.define("unittest_banana", new NounDefinition());
        dictionary.define("unittest_apple", new NounDefinition());
        dictionary.define("unittest_cherry", new NounDefinition());

        LinkedList<Word> list = dictionary.getWordList();

        int posApple = -1, posBanana = -1, posCherry = -1;

        for (int i = 0; i < list.size(); i++) {
            String kw = list.get(i).getKeyword();
            if (kw.equals("unittest_apple")) posApple = i;
            if (kw.equals("unittest_banana")) posBanana = i;
            if (kw.equals("unittest_cherry")) posCherry = i;
        }

        assertTrue(posApple != -1 && posBanana != -1 && posCherry != -1, "Phải tìm thấy đủ 3 từ");

        // Kiểm tra logic: Index của Apple buộc phải nhỏ hơn Banana, Banana nhỏ hơn Cherry
        assertTrue(posApple < posBanana, "Apple phải đứng trước Banana trong danh sách");
        assertTrue(posBanana < posCherry, "Banana phải đứng trước Cherry trong danh sách");

        // Dọn dẹp
        dictionary.drop("unittest_banana");
        dictionary.drop("unittest_apple");
        dictionary.drop("unittest_cherry");
    }

    @Test
    @Order(4)
    @DisplayName("Test 4: Xóa mục từ (Phải bay màu ở cả Map, List và File trên ổ cứng)")
    void testDropWord() {
        String targetWord = "unittest_ghost";
        dictionary.define(targetWord, new NounDefinition());

        File defFile = new File("database/" + targetWord + ".def");
        assertTrue(defFile.exists(), "File .def phải được sinh ra trên ổ cứng sau khi define");

        // Bóp cò xóa
        dictionary.drop(targetWord);

        assertNull(dictionary.lookup(targetWord), "Trong RAM phải mất từ này");
        assertFalse(defFile.exists(), "File .def vật lý trên ổ cứng phải bị tiêu hủy");
    }
}