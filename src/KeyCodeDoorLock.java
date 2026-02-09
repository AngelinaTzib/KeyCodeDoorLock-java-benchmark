
public class KeyCodeDoorLock {
    private boolean is_lock = true;
    private boolean hard_lock = false;
    private String code = "0000";
    private int attempts = 0;

    public void locked(boolean is_lock) {
        this.is_lock = is_lock;
    }
    public void hard_locked(boolean hard_lock) {
        this.hard_lock = hard_lock;
    }
    public void attempt(int attempts) {
        this.attempts = attempts;
    }


    public boolean enter_code(String user_code){
        if (user_code == this.code && this.hard_lock == false) {
            this.attempts = 0;
            if (this.is_lock == true) {
                this.is_lock = false;
            }
            else if (this.is_lock == false) {
                this.is_lock = true;
            }
            return true;
        }
        else {
            this.attempts += 1;
        }
        return false;
    }


    public boolean is_locked(){
        return this.is_lock;
    }


    public boolean is_hard_locked(){
        if (this.attempts == 3){
            this.hard_lock = true;
        }
        return this.hard_lock;
    }


    public boolean reset(String new_code){
        if (this.is_lock == false) {
            this.is_lock = true;
            this.attempts = 0;
            this.code = new_code;
            return true;
        }
        return false;
    }


    public boolean lock(){
        return this.is_lock = true;
    }





    public static void main(String[] args) {
    }
}