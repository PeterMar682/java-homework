import edu.fcps.karel2.Athlete;
import edu.fcps.karel2.Display;

// 繼承 Athlete 獲得 turnAround()
public class MirrorRobot extends Athlete {

    // 構造函數：在指定位置創建機器人，並強制面向西方 (WEST)
    public MirrorRobot(int x, int y) {
        // super(x, y, 方向, beepers); 2 繼承自 Display.WEST
        super(x, y, Display.WEST, Display.INFINITY);
    }

    // 定義右轉動作：左轉三次
    public void turnRight() {
        turnRight();
    }

    // 為所有繼承此類別的字母提供 display() 接口
    // 具體內容將在子類別（如 MirrorE）中重寫
    public void display() {
        // 預設為空
    }
}