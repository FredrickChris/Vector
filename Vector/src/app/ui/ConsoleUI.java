//Reads user interaction and process it with task service

package app.ui;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import app.model.Task;
import app.model.Error;
import app.model.Status;
import app.model.ViewResult;
import app.service.TaskService;
import app.service.TaskAnalysis;

public class ConsoleUI {
	
	private Scanner in = new Scanner(System.in);
	
    private TaskService service;
    private TaskAnalysis analysis;

    public ConsoleUI(TaskService service, TaskAnalysis analysis) {
        this.service = service;
        this.analysis = analysis;
    }
    
    
    //===============================//
    //          START METHOD         //
    //===============================//
    public void start() {
    	
    	service.readTasks();
    	
        while(true) {
            System.out.println("1. Create Task");
            System.out.println("2. View Task");
            System.out.println("3. Exit");

            innerLoop:
            while(true) {
                try {
                    System.out.println();
                    int caseNum = in.nextInt();
                    in.nextLine();
                    System.out.println();
                    System.out.println();

                    switch (caseNum) {
                    case 1:
                        createTask();
                        break innerLoop;

                    case 2:
                        viewTaskList();
                        break innerLoop;

                    case 3:
                        System.out.print("Program Exited.");
                        service.saveTasks();
                        return;

                    default:
                        System.out.println("Number not in range (1-3).");
                        break;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Choose a Number.");
                    in.nextLine();
                }
            }
        }
    }
    
    
    //===============================//
    //          CREATE TASK          //
    //===============================//
    private void createTask() {
    	
	    String title = newTitle("Title: ");
	   	
	   	String subject = newSubject("Subject: ");
	   	
	   	String description = newDescription("Description: ");
	   	
	   	LocalDate deadline = newDeadline("Deadline: ");
	   	
	   	Integer difficulty = newDifficulty("Difficulty: ");
	    
	   	Status status = newStatus("Status: ");
	   	
	   	System.out.println();
    	System.out.println("Options: ");
    	System.out.println("1. Save task");
    	System.out.println("2. Discard");

		while(true) {
			try {
		    	System.out.println();
    			int caseNum = in.nextInt();
				in.nextLine();
    	    	System.out.println();
    	    	System.out.println();
    			
				switch (caseNum) {
				case 1:
					service.createTask(title, subject, description, deadline, difficulty, status);
					System.out.println("Task Saved!");
			    	System.out.println();
			    	System.out.println();
					return;
				
				case 2:
			    	System.out.println("Task Discarded");
			    	System.out.println();
			    	System.out.println();
			    	return;
					
				default:
					System.out.println("Number not in range (1-2).");
					break;
				}
			}
			catch(InputMismatchException e){
				System.out.println("Invalid data type: int");
				in.nextLine();
    		}
		}
	}
    
    
    //===============================//
    //           VIEW TASK           //
    //===============================//
    private void viewTaskList() {
    	ArrayList<Task> tasks = service.getTaskList();
		ViewResult filtered;
		ViewResult sorted;
    	ArrayList<Task> sortedTasks;
    	
        while(true) {
	    	while(true) {
	    		filtered = filterTask(tasks);
	    		if (!filtered.getBack()) {
		    		sorted = sortTask(filtered.getTasks());
		    		if (!sorted.getBack()) {
		    			sortedTasks = sorted.getTasks();
		    			break;
		    		} //else sort was backed and it goes back to filter menu
	    		} else return; //sorted was backed out
	    	}
	    	
	    	loop:
	        while(true) {
	        	for (int i = 0; i < sortedTasks.size(); i++) {
	        		System.out.println((i + 1) + ". " + sortedTasks.get(i).getTitle());
	        	}
	        	System.out.println((sortedTasks.size() + 1) + ". Back");
	        	
	        	while(true) {
	        		try {
	        			System.out.println();
	        			int option = in.nextInt();
	        			in.nextLine();
	        			System.out.println();
	        			System.out.println();
	        			
	        			if (option == sortedTasks.size() + 1) {
	        				break loop;
	        			} else if (option > 0 && option < sortedTasks.size() + 1) {
	        				viewTaskDetails(sortedTasks.get(option - 1));
	        				break loop;
	        			} else {
	        				System.out.println("Number not in range (1-" + (sortedTasks.size() + 1) + ").");
	        			}
	        		} catch (InputMismatchException e) {
	        			System.out.println("Choose a Number.");
	        			in.nextLine();
	        		}
	        	}
	        }
        }
    }
    
    
    private void viewTaskDetails(Task task) {
    	while(true) {
	    	System.out.println("Title: " + task.getTitle());
	    	System.out.println();
	    	System.out.println("Subject: " + task.getSubject());
	    	System.out.println();
	    	System.out.println("Description: " + task.getDescription());
	    	System.out.println();
	    	System.out.println("Deadline: " + task.getDeadline());
	    	System.out.println();
	    	System.out.println("Difficulty: " + task.getDifficulty());
	    	System.out.println();
	    	System.out.println("Status: " + task.getStatus().getMessage());
	    	System.out.println();
	    	System.out.println("Options: ");
	    	System.out.println("1. Edit Task");
	    	System.out.println("2. Delete Task");
	    	System.out.println("3. Change Status");
	    	System.out.println("4. Back");
	    	
	    	innerLoop:
	    	while(true) {
		    	try {
			    	System.out.println();
		    		int caseNum = in.nextInt();
    				in.nextLine();
			    	System.out.println();
			    	System.out.println();
			    	
					switch (caseNum) {
					case 1:
						editTask(task);
						break innerLoop;

					case 2:
						if(deleteTask(task)) return;
						else break innerLoop;
						
					case 3:
				    	String title = task.getTitle();
				    	String subject = task.getSubject();
				    	String description = task.getDescription();
				    	LocalDate deadline = task.getDeadline();
				    	Integer difficulty = task.getDifficulty();
				    	Status status = newStatus("Set Status: ");
						service.editTask(task.getId(), title, subject, description, deadline, difficulty, status);
						break innerLoop;
						
					case 4:
						return;
						
					default:
						System.out.println("Number not in range (1-3).");
						break;
					}
		    	} catch(InputMismatchException e){
					System.out.println("Choose a Number.");
					in.nextLine();
				}
	    	}
    	}
    }
    
    
    //===============================//
    //           EDIT TASK           //
    //===============================//
    private void editTask(Task task) {
    	String title = task.getTitle();
    	String subject = task.getSubject();
    	String description = task.getDescription();
    	LocalDate deadline = task.getDeadline();
    	Integer difficulty = task.getDifficulty();
    	Status status = task.getStatus();
    	
    	while(true) {
	    	System.out.println("Title: " + title);
	    	System.out.println();
	    	System.out.println("Subject: " + subject);
	    	System.out.println();
	    	System.out.println("Description: " + description);
	    	System.out.println();
	    	System.out.println("Deadline: " + deadline);
	    	System.out.println();
	    	System.out.println("Difficulty: " + difficulty);
	    	System.out.println();
	    	System.out.println("Status: " + status.getMessage());
	    	System.out.println();
	    	System.out.println("Options: ");
	    	System.out.println("1. Change Title");
	    	System.out.println("2. Change Subject");
	    	System.out.println("3. Change Description");
	    	System.out.println("4. Change Deadline");
	    	System.out.println("5. Change Difficulty");
	    	System.out.println("6. Change Status");
	    	System.out.println("7. Save Changes");
	    	System.out.println("8. Discard Changes");
    		
	    	innerLoop:
    		while(true) {
    			try {
    		    	System.out.println();
    				int caseNum = in.nextInt();
    				in.nextLine();
    		    	System.out.println();
    		    	System.out.println();
    		    	
    				
					switch (caseNum) {
					case 1:
					    title = newTitle("New Title: ");
						break innerLoop;
					
					case 2:
					   	subject = newSubject("New Subject: ");
						break innerLoop;
						
					case 3:
						description = newDescription("New Description: ");
						break innerLoop;
						
					case 4:
						deadline = newDeadline("New Deadline: ");
						break innerLoop;
						
					case 5:
					   	difficulty = newDifficulty("New Difficulty: ");
						break innerLoop;
						
					case 6:
						status = newStatus("New Status: ");
						break innerLoop;

					case 7: 
						service.editTask(task.getId(), title, subject, description, deadline, difficulty, status);
						System.out.println("Changes Saved!");
				    	System.out.println();
				    	System.out.println();
						return;
						
					case 8: 
				    	System.out.println("Changes Discarded");
				    	System.out.println();
				    	System.out.println();
						return;
						
					default:
						System.out.println("Number not in range (1-7).");
						break;
					}
    			} catch(InputMismatchException e){
					System.out.println("Choose a Number.");
					in.nextLine();
	    		}
    		}
    	}
    }
    
    
    //===============================//
    //          DELETE TASK          //
    //===============================//
    private boolean deleteTask(Task task) {
    	System.out.println("Are you sure? Once the task has been deleted, it can never be recovered.");
    	System.out.println("1. Yes");
    	System.out.println("2. No");
    	
    	while(true) {
	    	try {
		    	System.out.println();
				int caseNum = in.nextInt();
				in.nextLine();
		    	System.out.println();
		    	System.out.println();
		    	
				
				switch (caseNum) {
	    		case 1:
	    			service.deleteTask(task.getId());
	    			System.out.println("Task Deleted.");
	    			System.out.println();
	    			System.out.println();
	    			return true;
	    			
	    		case 2:
	    			return false;
	    			
	    		default: 
	    			System.out.println("Number not in range. (1-2)");
	    		}
	    	} catch(InputMismatchException e){
				System.out.println("Choose a Number.");
				in.nextLine();
			}
    	}
    }
    
    
    //===============================//
    //            SORTING            //
    //===============================//
    private ViewResult sortTask(ArrayList<Task> tasks) {
    	System.out.println("Options: ");
    	System.out.println("1. Sort by Deadline");
    	System.out.println("2. Sort by Priority");
    	System.out.println("3. Back");

    	while(true) {
	    	try {
		    	System.out.println();
	    		int caseNum = in.nextInt();
				in.nextLine();
		    	System.out.println();
		    	System.out.println();
		    	
				switch (caseNum) {
				case 1:
					return new ViewResult(analysis.sortByDeadline(tasks), false);
					
				case 2:
					return new ViewResult(analysis.sortByPriority(tasks), false);
					
				case 3:
					return new ViewResult(null, true);
					
				default:
					System.out.println("Number not in range (1-3).");
					break;
				}
	    	} catch(InputMismatchException e){
				System.out.println("Choose a Number.");
				in.nextLine();
			}
    	}
    }
    
    
    //===============================//
    //            FILTERS            //
    //===============================//
    private ViewResult filterTask(ArrayList<Task> tasks) {
    	
    	ArrayList<Task> filtered;
    	
    	while(true) {
	    	System.out.println("Options: ");
			System.out.println("1. No Filter");
			System.out.println("2. Filter by Deadline");
			System.out.println("3. Filter by Difficulty");
			System.out.println("4. Filter by Status");
			System.out.println("5. Back");	
	
			innerLoop:
	    	while(true) {
		    	try {
			    	System.out.println();
		    		int caseNum = in.nextInt();
					in.nextLine();
			    	System.out.println();
			    	System.out.println();
			    	
					switch (caseNum) {
					case 1:
						return new ViewResult(tasks, false);
						
					case 2:
						filtered = filterByDeadline(tasks);
						if(filtered != null) return new ViewResult(filtered, false);
						else break innerLoop;
	
					case 3:
						filtered = filterByDifficulty(tasks);
						if(filtered != null) return new ViewResult(filtered, false);
						else break innerLoop;
						
					case 4:
						filtered = filterByStatus(tasks);
						if(filtered != null) return new ViewResult(filtered, false);
						else break innerLoop;
						
					case 5:
						return new ViewResult(null, true);
						
					default:
						System.out.println("Number not in range (1-5).");
						break;
					}
					
		    	} catch(InputMismatchException e){
					System.out.println("Choose a Number.");
					in.nextLine();
				}
	    	}
    	}
    }
    
    
    private ArrayList<Task> filterByDeadline(ArrayList<Task> tasks) {
    	ArrayList<Task> filtered;
    	
    	while(true) {
	    	System.out.println("1. Search by days before Deadline");
	    	System.out.println("2. Search by date of Deadline");
	    	System.out.println("3. No Deadline");
	    	System.out.println("4. Back");
	
	    	innerLoop:
	    	while(true) {
	    		try {
			    	System.out.println();
		    		int caseNum = in.nextInt();
					in.nextLine();
			    	System.out.println();
			    	System.out.println();
			    	
					switch (caseNum) {
					case 1:
						filtered = filterByDays(tasks);
						if(filtered != null) return filtered;
						else break innerLoop;
						
					case 2:
						filtered = filterByDate(tasks);
						if(filtered != null) return filtered;
						else break innerLoop;
	
					case 3:
						filtered = filterByNoDeadline(tasks);
						if(filtered != null) return filtered;
						else break innerLoop;
						
					case 4:
						return null;
						
					default:
						System.out.println("Number not in range (1-4).");
						break;
					}
		    	} catch(InputMismatchException e){
					System.out.println("Choose a Number.");
					in.nextLine();
				}
	    	}
    	}
    }
    
    
    private ArrayList<Task> filterByDays(ArrayList<Task> tasks) {
    	System.out.print("Enter days before Deadline: ");
    	while(true) {
    		try {
    			return analysis.filterByDays(tasks, Integer.parseInt(in.nextLine()));
    		} catch (NumberFormatException e) {
				System.out.println("Choose a Number.");
    		}
    	}
    }
    
    
    private ArrayList<Task> filterByDate(ArrayList<Task> tasks) {
    	return analysis.filterByDate(tasks, newDeadline("Enter Date of Deadline: "));
    }
    
    
    private ArrayList<Task> filterByNoDeadline(ArrayList<Task> tasks) {
    	return analysis.filterByDate(tasks, null);
    }
    
    
    private ArrayList<Task> filterByDifficulty(ArrayList<Task> tasks) {
    	Integer min = newDifficulty("Min Difficulty: ");
    	System.out.println();
    	Integer max = newDifficulty("Max Difficulty: ");
    	
    	return analysis.filterByDifficulty(tasks, min, max);
    }
    
    
    private ArrayList<Task> filterByStatus(ArrayList<Task> tasks) {
    	return analysis.filterByStatus(tasks, newStatus("Status Filter: "));
    }
    
    
    //===============================//
    //        VARIABLE ENTRIES       //
    //===============================//
    private String newTitle(String message) {
    	System.out.print(message);
	    String title = in.nextLine();
	   	while(service.validateTitle(title) == Error.TITLE) {
	   		System.out.println(Error.TITLE.getMessage());
	   		title = in.nextLine();
	   	}
	   	System.out.println();
	   	return title;
    }
    
    private String newSubject(String message) {
    	System.out.print(message);
	   	String subject = in.nextLine();
	   	while(service.validateSubject(subject) == Error.SUBJECT) {
	   		System.out.println(Error.SUBJECT.getMessage());
	   		subject = in.nextLine();
	   	}
	   	System.out.println();
	   	return subject;
    }
    
    private String newDescription(String message) {
    	System.out.print(message);
	   	String description = in.nextLine();
	   	while(service.validateDescription(description) == Error.DESCRIPTION) {
	   		System.out.println(Error.DESCRIPTION.getMessage());
	   		description = in.nextLine();
	   	}
	   	System.out.println();
	   	return description;
    }
    
    private LocalDate newDeadline(String message) {
    	System.out.print(message);
	   	LocalDate deadline = null;
	   	Error deadlineError = null;
	   	while (deadline == null || deadlineError != null) {
	   	    String stringDeadline = in.nextLine();
	   	    if (stringDeadline.isBlank()) {
	   	        break;
	   	    }
	   	    try {
	   	        deadline = LocalDate.parse(stringDeadline);
	   	        deadlineError = service.validateDeadline(deadline);
	   	        if (deadlineError != null) {
	   	            System.out.println(deadlineError.getMessage());
	   	        }
	   	    } catch (DateTimeParseException e) {
	   	        System.out.println("Invalid Date / Format: YYYY-MM-DD");
	   	    }
	   	}
	   	System.out.println();
	   	return deadline;
    }
    
    private Integer newDifficulty(String message) {
    	System.out.print(message);
	   	Integer difficulty = null;
	   	Error difficultyError = null;
	   	while (difficulty == null || difficultyError != null) {
	   	    String stringDifficulty = in.nextLine();
	   	    if (stringDifficulty.isBlank()) {
	   	        break;
	   	    }
	   	    try {
	   	        difficulty = Integer.parseInt(stringDifficulty);
	   	        difficultyError = service.validateDifficulty(difficulty);
	   	        if (difficultyError != null) {
	   	            System.out.println(difficultyError.getMessage());
	   	        }
	   	    } catch (NumberFormatException e) {
	   	        System.out.println("Invalid data type: Integer");
	   	    }
	   	}
	   	System.out.println();
	   	return difficulty;
    }
    
    private Status newStatus(String message) {
    	System.out.println(message);
    	System.out.println("1. Completed");
    	System.out.println("2. In Progress");
    	System.out.println("3. Pending");
    	
    	while(true) {
	    	try {
		    	System.out.println();
	    		int caseNum = in.nextInt();
				in.nextLine();
		    	System.out.println();
		    	System.out.println();
		    	
				switch (caseNum) {
				case 1:
					return Status.COMPLETED;
					
				case 2:
					return Status.IN_PROGRESS;
					
				case 3: 
					return Status.PENDING;
					
				default:
					break;
				}
	    	} catch(InputMismatchException e){
				System.out.println("Choose a Number.");
				in.nextLine();
			}
    	}
    }
}
