CompSci Yr 2 CS2004 Algorithms and their Applications Coderunner - 2336827 Adam El Edrissi Calvo Flores

ORIGINAL EXAMINATION DATE: 07/05/2025 14:30 BST (2h)


DESCRIPTION OF THE ASSESSMENT

The Travelling Salesperson Problem (TSP) is a classic combinatorial optimisation problem in which a salesperson must visit n cities, exactly once each, and return to the starting city while minimising the total travel distance or cost. Each pair of cities has an associated travel cost, which could be based on distance, time, or other factors. The objective is to find the optimal sequence in which the cities should be visited in order to achieve the shortest possible route. The problem is NP-hard, meaning that as the number of cities increases, the number of possible routes grows exponentially, making an exhaustive search computationally infeasible for large instances.
In the TSP, a distance matrix is used to represent the travel cost (or distance) between every pair of cities. If there are n cities, the distance matrix is n × n where:

•	Dij represents the travel cost from city i to city j.

•	The diagonal elements Dii are 0, since the cost to travel to the same city is zero.

•	The matrix is symmetric, where distances are the same in both directions (Dij = Dji).

Given the complexity of finding an exact optimal solution, heuristic search algorithms can be employed to derive near-optimal solutions efficiently. A permutation representation is a natural and effective way to encode solutions for the TSP. Since the problem requires visiting n cities exactly once before returning to the starting city, a valid solution can be represented as a sequence (permutation) of city indices.
A solution is stored in vector format i.e. as a 1-dimensional list of length n, where each element represents a city, and its position in the list determines the order in which the cities are visited.

Example (n = 6 cities):

[3, 2, 5, 1, 4, 6]

•	The salesperson starts at city 3,

•	Then visits city 2, city 5, city 1, city 4, and city 6,

•	Finally, they return to city 3 to complete the tour.

This ensures that each city is visited exactly once.
The fitness function evaluates how good a given solution (tour) is by calculating the total travel cost (distance, time, or fuel cost) of the tour, T. The objective is to minimise this value. The fitness function can be calculated using the following formula:

f(T) = [∑_(i=1)^(N-1) d(t_i,t_i+1)]+d(t_N,t_1)

There are six [6] questions for this task that require method(s) / class(es) to be implemented to perform certain functions. Note that some of the solutions could benefit from calling methods that have been implemented for previous questions.
Solutions will be tested rigorously [automatically]. For example, invalid input and test data (null, empty list, the wrong size, etc..) will be used. The methods MUST be able to cater for this.

Q1. Is Valid Matrix	Write a method that takes in a distance matrix and returns an integer indicating whether the matrix is valid or invalid. A matrix is valid if it is square, symmetric, has non-negative distances, and has zeros on the diagonal. The matrix will be represented as a 2-dimensional array.

Q2. Initial Starting Point	Write a method that generates an initial starting tour. The tour should be a valid permutation of the cities and must include all cities exactly once. The method should take in n as a parameter and return the tour in vector format (e.g., an ArrayList of integers).

Q3. Check if Tour is Complete and Valid	Write a method that takes in a tour (solution) and a distance matrix and returns a value indicating whether the solution is a valid complete tour.

Q4. Fitness Function	Write a method that takes in a distance matrix and a solution (tour) and returns the fitness value (see description of the fitness above).

Q5. Small Change Operator	Write a method that modifies the current solution by making a small change (swapping two cities in the permutation). The method should take in the current tour and return a new modified tour (a copy MUST be returned). The new solution must still be a valid permutation of cities. Note that the arrangement will be a vector format, such as an ArrayList of integers.

Q6. Solving the Problem	Write a Java class that, given the number of cities, a distance matrix, and the number of iterations, applies a single-population heuristic search algorithm of your choice and returns a valid tour as output. This class can contain the components from the previous questions.

Details to note for Q6:

1)	A Java class will need submitting and NOT just a method.

2)	The code for the problem will need to be called through a static method that takes two parameters as described above.

3)	The required number of fitness function calls (iterations) will be for example in the format of int, short, Integer or Short.

4)	Normal checks on the input parameters will need to be made, e.g. the fitness function calls (iterations) being greater than one [1] etc...

5)	The method will need to return a solution to the problem. e.g. an ArrayList of integers.


FUNCTIONAL REQUIREMENTS AND FORMAT OF THE COURSEWORK ASSESSMENT

Java program code will need to be individually written.
The followings are important additional details to note:

1) The method(s)/class(es) just need to answer questions 1-6.

2) There is not a need for a user interface or any input from any user.

3) None of the methods should display any text to the screen, i.e. there is no need for calling System.out.println.

4) The problem will need a heuristic search technique to solve the problem, ANY single population algorithm can be used e.g. Hill Climbing, Simulated Annealing, etc...

5) Do not be tempted to run the code for a long period of time, ignoring the specified number of fitness function calls (iterations). The run time will be checked for a large and small number of fitness function calls not being the same.

6) It is very easy to set up a test-rig to simulate how the test is going to be implemented, you should try and do this as it will make the actual test easier to complete.
