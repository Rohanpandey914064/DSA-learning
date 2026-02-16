import heapq
import numpy as np
import matplotlib.pyplot as plt
import matplotlib.animation as animation
from collections import deque

# --- 1. CONFIGURATION ---
GRID_SIZE = 10
OBSTACLES = [(2, 2), (2, 3), (3, 2), (3, 3), (6, 7), (7, 7), (7, 6)]

# Agent Definitions: (start_x, start_y, goal_x, goal_y)
AGENT_SPECS = {
    'A': ((0, 0), (9, 9), 'red'),
    'B': ((9, 0), (0, 9), 'blue')
}

# --- 2. CORE PATHFINDING LOGIC: TIME-SPACE A* ---

class Agent:
    def __init__(self, name, start, goal, color):
        self.name = name
        self.start = start
        self.goal = goal
        self.color = color
        self.path = deque([start]) # Initial path starts at the start node

def heuristic(current, goal):
    """Manhattan distance heuristic."""
    return abs(current[0] - goal[0]) + abs(current[1] - goal[1])

def collision_aware_a_star(agent, grid_size, obstacles, reservation_table):
    """
    A* algorithm that searches in the time-space domain (x, y, t).
    It checks the reservation_table to avoid collisions with other agents.
    """
    start_node = (agent.start[0], agent.start[1], 0) # (x, y, time)
    
    # Priority Queue: (f_cost, time, x, y, path)
    open_list = [(0 + heuristic(agent.start, agent.goal), 0, start_node)]
    
    # Stores the lowest g_cost found so far for a state (x, y, t)
    g_costs = {start_node: 0}
    
    # Stores the cheapest path found to reach a node
    came_from = {start_node: None}
    
    best_path = None

    while open_list:
        f_cost, current_time, current_node = heapq.heappop(open_list)
        x, y, t = current_node
        
        # Check if goal is reached
        if (x, y) == agent.goal:
            best_path = []
            while current_node is not None:
                best_path.append(current_node[:2]) # Just store (x, y)
                current_node = came_from[current_node]
            return list(reversed(best_path))

        # Explore neighbors (4 directions + wait/stay)
        for dx, dy in [(0, 1), (0, -1), (1, 0), (-1, 0), (0, 0)]:
            next_x, next_y = x + dx, y + dy
            next_t = t + 1
            next_pos = (next_x, next_y)
            next_node = (next_x, next_y, next_t)
            
            # --- Boundary, Obstacle, and Collision Checks ---
            
            # 1. Boundary Check
            if not (0 <= next_x < grid_size and 0 <= next_y < grid_size):
                continue
            
            # 2. Obstacle Check
            if next_pos in obstacles:
                continue
            
            # 3. Node Conflict Check: Another agent is at (next_x, next_y) at time next_t
            if reservation_table.get(next_node) is not None:
                continue
            
            # 4. Swap Conflict Check (Optional/Simplified):
            # Check if (x, y) at time next_t is reserved, implying another agent moved from (next_x, next_y)
            # This check is often more complex, but we rely mainly on Node Conflict (3) for robustness here.
            
            # --- A* Cost Update ---
            new_g_cost = g_costs[current_node] + 1
            
            if next_node not in g_costs or new_g_cost < g_costs[next_node]:
                g_costs[next_node] = new_g_cost
                f_cost = new_g_cost + heuristic(next_pos, agent.goal)
                
                # Push to priority queue
                heapq.heappush(open_list, (f_cost, next_t, next_node))
                came_from[next_node] = current_node
    
    return None # Path not found

def find_paths(grid_size, obstacles):
    """
    Iterative solver to find paths for all agents sequentially, updating
    the reservation table after each successful path search.
    """
    agents = [
        Agent('A', *AGENT_SPECS['A']),
        Agent('B', *AGENT_SPECS['B'])
    ]
    
    # Reservation Table: (x, y, t) -> agent_name
    reservation_table = {}
    
    # Note: The order of agents matters (Agent A gets priority for reservations)
    
    for agent in agents:
        path = collision_aware_a_star(agent, grid_size, obstacles, reservation_table)
        
        if path is None:
            print(f"Error: Path for Agent {agent.name} could not be found.")
            return None, None

        # Store the found path
        agent.path = deque(path)
        
        # Populate the reservation table with the time-space positions of the found path
        for t, (x, y) in enumerate(path):
            reservation_table[(x, y, t)] = agent.name
            
        print(f"Agent {agent.name} path found (Length: {len(path)-1})")

    # Pad the shorter path with its goal location to synchronize animation
    max_len = max(len(a.path) for a in agents)
    for agent in agents:
        while len(agent.path) < max_len:
            agent.path.append(agent.path[-1]) # Stay at the goal
            
    return agents, max_len

# --- 3. ANIMATION LOGIC ---

def animate_cooperative_path(agents, max_steps):
    """Sets up and runs the grid animation."""
    
    fig, ax = plt.subplots(figsize=(6, 6))
    ax.set_xlim(-0.5, GRID_SIZE - 0.5)
    ax.set_ylim(-0.5, GRID_SIZE - 0.5)
    ax.set_xticks(np.arange(-0.5, GRID_SIZE, 1), minor=True)
    ax.set_yticks(np.arange(-0.5, GRID_SIZE, 1), minor=True)
    ax.grid(which='minor', color='k', linestyle='-', linewidth=0.5)
    ax.tick_params(which='minor', size=0)
    ax.set_aspect('equal', adjustable='box')
    ax.set_title("Cooperative Path Planners")

    # Plot Obstacles
    for x, y in OBSTACLES:
        ax.add_patch(plt.Rectangle((x - 0.5, y - 0.5), 1, 1, color='gray', alpha=0.8))

    # Plot Goals and Starts
    for name, agent_spec in AGENT_SPECS.items():
        start, goal, color = agent_spec
        # Start (Circle)
        ax.plot(start[0], start[1], marker='o', color=color, markersize=10, linestyle='', label=f'Start {name}')
        # Goal (Star)
        ax.plot(goal[0], goal[1], marker='*', color=color, markersize=15, linestyle='', label=f'Goal {name}')

    # Initialize agent plots
    agent_plots = []
    for agent in agents:
        # NOTE: Initialize with lists for compatibility with FuncAnimation blitting
        plot, = ax.plot([agent.path[0][0]], [agent.path[0][1]], marker='o', color=agent.color, markersize=15, linestyle='', zorder=5)
        agent_plots.append(plot)

    def update(frame):
        """Update function for the animation, runs for each time step."""
        current_time = frame
        ax.set_title(f"Cooperative Path Planners (Time: {current_time})")
        
        for i, agent in enumerate(agents):
            if current_time < len(agent.path):
                x, y = agent.path[current_time]
                
                # *** FIX for "RuntimeError: x must be a sequence" ***
                # set_data requires the x and y arguments to be sequences (lists or numpy arrays)
                agent_plots[i].set_data([x], [y]) 
                
                agent_plots[i].set_label(f'{agent.name} ({x},{y})')

        # Update legend
        ax.legend([p for p in agent_plots], [p.get_label() for p in agent_plots], loc='upper right')
        
        return agent_plots

    ani = animation.FuncAnimation(
        fig, 
        update, 
        frames=max_steps, 
        interval=500, # 500ms delay between frames
        blit=True, 
        repeat=True
    )
    plt.show()

# --- 4. EXECUTION ---

if __name__ == "__main__":
    
    # 1. Find the collision-free paths
    agents, max_steps = find_paths(GRID_SIZE, OBSTACLES)

    if agents:
        print("\nStarting Animation...")
        # 2. Animate the synchronized movement
        animate_cooperative_path(agents, max_steps)