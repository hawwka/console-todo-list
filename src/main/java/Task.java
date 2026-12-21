import java.time.LocalDate;

public class Task {
        private Long Id;
        private String name;
        private boolean status = false;
        private String descripiton;

        private int priority;
        private LocalDate deadline;


        public Task(String name) {
            this.name = name;
        }
        
        public Long getId() {
            return Id;
        }

        public void setId(Long Id) {
            this.Id = Id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
        
        public boolean getStatus() {
            return status;
        }
        
        public void setStatus(boolean status) {
            status = true;
        }

        public String getDescription() {
            return descripiton;
        }

        public void setDescription(String description) {
            this.descripiton = description;
        }

        public int getPriority() {
            return  priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public LocalDate getDeadline() {
            return deadline;
        }

        public void setDeadline(LocalDate deadline) {
            this.deadline = deadline;
        }
    }
