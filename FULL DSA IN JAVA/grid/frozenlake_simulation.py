import gymnasium as gym

# Create the FrozenLake environment (with visual mode)
env = gym.make("FrozenLake-v1", render_mode="human")

# Reset the environment
state, info = env.reset()
done = False
total_reward = 0

print("Starting FrozenLake simulation...\n")

# Run one episode
while not done:
    env.render()
    
    # Take a random action
    action = env.action_space.sample()
    
    # Step through the environment
    next_state, reward, terminated, truncated, info = env.step(action)
    
    done = terminated or truncated
    total_reward += reward
    
    print(f"Action: {action}, Reward: {reward}, Next State: {next_state}, Done: {done}")

print("\nEpisode finished!")
print("Total reward:", total_reward)

env.close()
