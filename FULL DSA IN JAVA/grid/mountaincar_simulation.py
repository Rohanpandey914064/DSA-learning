import gymnasium as gym
env = gym.make("MountainCar-v0", render_mode="human")

state, info = env.reset()
done = False
total_reward = 0

print("Starting MountainCar simulation...\n")

while not done:
    env.render()
    action = env.action_space.sample()
    next_state, reward, terminated, truncated, info = env.step(action)
    total_reward += reward
    done = terminated or truncated

    print(f"Action: {action}, State: {next_state}, Reward: {reward}, Done: {done}")

print("\nEpisode finished!")
print("Total reward:", total_reward)
env.close()
