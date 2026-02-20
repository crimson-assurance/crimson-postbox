import { build } from 'esbuild'

await build({
  entryPoints: ['src/main/frontend/index.js'],
  bundle: true,
  outfile: 'src/main/resources/static/application.js',
  format: 'esm',
  minify: true,
})
