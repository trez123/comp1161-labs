// import java.io.BufferedReader;
// import java.io.IOException;
// import java.io.InputStreamReader;

// public class Tester {
//     public static void main(String[] args) throws IOException {
//         BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
//         try {
//             AssignPlan aplan= new AssignPlan();
//             String inline = bufferedReader.readLine().replaceAll("\\s+$", "");
//             String[] firstMultipleInput= inline.split(" ");
          
//             if (firstMultipleInput.length ==5)
//             {
//                 String highestPriorityItem = firstMultipleInput[0];
//                 int numOutStanding = Integer.parseInt(firstMultipleInput[1]);
//                 int numComplete = Integer.parseInt(firstMultipleInput[2]);
//                 int hoursAvailable = Integer.parseInt(firstMultipleInput[3]);
//                 double totalPoints = Double.parseDouble(firstMultipleInput[4]);
//                 AssignPlan a = new AssignPlan(highestPriorityItem,numOutStanding,numComplete,hoursAvailable,totalPoints);
//                 aplan = a;
//               }
//               if (firstMultipleInput.length ==1)
//               {
//                 int numOutStanding = Integer.parseInt(firstMultipleInput[0]);
//                 AssignPlan a = new AssignPlan(numOutStanding);
//                 aplan = a;
//               }
//               String aname = bufferedReader.readLine();
//               if (aname.length() >0)
//                    aplan.setPriorityTo(aname);

              
//               int assigns = Integer.parseInt(bufferedReader.readLine().trim());
//               aplan.setAssigns(aplan.getNumAssignments()+assigns);
//               for (int anum=0; anum<assigns;anum++)
//               {
//                 try {
//                     String secondInput= bufferedReader.readLine();              
//                     if (!(secondInput==null))
//                     {
//                       String[] secondMultipleInput = secondInput.replaceAll("\\s+$", "").split(" ");
//                       if (secondMultipleInput.length ==4)
//                       {
//                          String uaname = secondMultipleInput[0];
//                          int effort = Integer.parseInt(secondMultipleInput[1]);
//                          int resources = Integer.parseInt(secondMultipleInput[2]);
//                          int difficulty = Integer.parseInt(secondMultipleInput[3]);
//                          if (difficulty > 2)
//                             aplan.handleUrgentAssignment(uaname, effort, resources, difficulty);
//                          else
//                             aplan.handleAssignment(effort);
                            
//                       }
               
//                 } 
            
//               } catch (IOException ex) {
//                 throw new RuntimeException(ex);
//                  }
//             }//for anum 
            
//             System.out.println(aplan.toString());
     
//          } catch (IOException ex) {
//                 throw new RuntimeException(ex);
//                  }
         
//      bufferedReader.close();
//     }
// }